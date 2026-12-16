package com.vehicle.gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;

/**
 * IP + Path 粒度的 Redis Sliding Window 限流
 * Order = -90 — 在 JwtAuthFilter 之后执行
 * Gateway 必须使用 ReactiveStringRedisTemplate (reactive context)
 */
@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    @Autowired
    private ReactiveStringRedisTemplate redis;  // MUST be Reactive for Gateway

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyyMMddHHmm");

    // Lua 原子脚本: INCR + EXPIRE
    private static final DefaultRedisScript<Long> INCR_EXPIRE = new DefaultRedisScript<>(
        "local c = redis.call('INCR', KEYS[1]) " +
        "if c == 1 then redis.call('EXPIRE', KEYS[1], ARGV[1]) end " +
        "return c",
        Long.class
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String ip = "127.0.0.1";
        if (request.getRemoteAddress() != null && request.getRemoteAddress().getAddress() != null) {
            ip = request.getRemoteAddress().getAddress().getHostAddress();
        }
        String path = request.getURI().getPath();
        String minute = LocalDateTime.now().format(FMT);
        String key = "rate_limit:" + ip + ":" + path + ":" + minute;

        // 登录接口限流更严: 10次/分钟, 其他 60次/分钟
        int threshold = path.contains("/auth/login") ? 10 : 60;

        return redis.execute(INCR_EXPIRE, Collections.singletonList(key), "60")
            .defaultIfEmpty(0L)
            .flatMap(count -> {
                if (count > threshold) {
                    exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
                    exchange.getResponse().getHeaders().add("Retry-After", "60");
                    String body = "{\"code\":429,\"msg\":\"Too many requests. Retry after 60s.\"}";
                    return exchange.getResponse().writeWith(
                        Mono.just(exchange.getResponse().bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8)))
                    );
                }
                return chain.filter(exchange);
            })
            .onErrorResume(e -> {
                // Redis 宕机 → 降级放行 (不阻塞业务)
                return chain.filter(exchange);
            });
    }

    @Override
    public int getOrder() {
        return -90;  // AFTER JwtAuthFilter(-100)
    }
}
