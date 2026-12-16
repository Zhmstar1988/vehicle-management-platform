package com.vehicle.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

/**
 * JWT Authentication Filter (Spring Cloud Gateway Reactive)
 * Order = -100 — Execute BEFORE RateLimitFilter
 * 使用 JJWT 0.12.x API: Jwts.parser().verifyWith(key).build()
 */
@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {

    /** 白名单路径 — 不需要 JWT 认证 */
    private static final List<String> WHITELIST = Arrays.asList(
        "/api/auth/login",
        "/api/auth/register",
        "/api/auth/captcha",
        "/api/auth/public/**",
        "/actuator/**",
        "/v3/api-docs/**"
    );

    @Value("\")
    private String secret;

    /** 懒加载签名密钥 (JJWT 0.12.x use HMAC-SHA) */
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 1. 白名单直接放行
        if (isWhitelisted(path)) {
            return chain.filter(exchange);
        }

        // 2. 从 Header 取 Authorization
        String token = request.getHeaders().getFirst("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            return unauthorized(exchange, "Missing or invalid Authorization header");
        }

        // 3. JJWT 0.12.x 解析 (verifyWith + build + parseSignedClaims)
        try {
            String jwt = token.substring(7);
            Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

            // 4. 注入下游微服务 Header (X-User-Id, X-User-Role, X-Username)
            ServerHttpRequest mutated = request.mutate()
                .header("X-User-Id", claims.getSubject())
                .header("X-User-Role", claims.get("role", String.class) != null ? claims.get("role", String.class) : "employee")
                .header("X-Username", claims.get("username", String.class) != null ? claims.get("username", String.class) : "")
                .header("X-Trace-Id", java.util.UUID.randomUUID().toString())
                .build();

            return chain.filter(exchange.mutate().request(mutated).build());

        } catch (Exception e) {
            return unauthorized(exchange, "Token invalid or expired: " + e.getMessage());
        }
    }

    private boolean isWhitelisted(String path) {
        for (String wl : WHITELIST) {
            if (wl.endsWith("/**")) {
                String prefix = wl.substring(0, wl.length() - 3);
                if (path.startsWith(prefix)) return true;
            } else if (wl.equals(path)) {
                return true;
            }
        }
        return false;
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String msg) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().add("Content-Type", "application/json");
        String body = "{\"code\":401,\"msg\":\"" + msg + "\"}";
        return exchange.getResponse().writeWith(
            Mono.just(exchange.getResponse().bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8)))
        );
    }

    @Override
    public int getOrder() {
        return -100;  // JwtAuthFilter 最先执行
    }
}
