# 缓存策略

## 三级缓存

1. L1 Caffeine: 本地热点缓存 (1000 items, 5min)
2. L2 Redis: 分布式缓存 (TTL 按业务设定)
3. L3 MySQL: 持久化

## Key 设计

- vehicle:{id} → 车辆详情
- vehicle:plate:{chepaihao} → 按车牌查询
- license:expiring:{date} → 即将过期证件
- rate_limit:{ip}:{path}:{minute} → 限流计数

## 缓存问题处理

- 穿透: 布隆过滤器 + 空值缓存
- 击穿: Redisson 分布式锁
- 雪崩: 随机 TTL + 分级失效