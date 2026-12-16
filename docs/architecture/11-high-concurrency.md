# 高并发优化 (10 万 QPS 目标)

## 5 层优化

### 1. 网关层
- Gateway Reactive Netty pooled allocator
- Sentinel 熔断降级
- JwtAuthFilter / RateLimitFilter 极轻量

### 2. 服务层
- HPA 自动扩缩 (min=3 max=50)
- Caffeine L1 本地缓存
- Redis L2 分布式缓存

### 3. 数据层
- ShardingSphere 分库分表 (4库4表)
- Redis 热点缓存 (车辆详情按 plate 查询)
- MyBatis-Plus 批量 SQL

### 4. 异步化
- RocketMQ 解耦 (notification/reporting)
- ClickHouse 异步聚合

### 5. 连接池
- Druid max-active=500
- Redisson 连接池
- MySQL 主从读写分离