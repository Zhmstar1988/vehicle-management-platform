# 架构总览

## 原始单体 vs 分布式微服务

| 维度 | 原始单体 (springbootg2g8t) | 分布式微服务 (vehicle-management-platform) |
|------|---------------------------|----------------------------------------|
| 架构 | Spring Boot 2.2.2 monolith | Spring Boot 3.2.5 + Spring Cloud Alibaba |
| 数据库 | 单库 springbootg2g8t | 每个服务独立库 + ShardingSphere + Seata AT |
| 认证 | Shiro session | JWT (jjwt 0.12.6) + Gateway GlobalFilter |
| 网关 | 无 | Spring Cloud Gateway (reactive) + Sentinel |
| 事务 | 本地 @Transactional | Seata AT 分布式事务 (maintenance 协调者) |
| 注册中心 | 无 | Nacos 2.3.2 |
| 消息 | 无 | RocketMQ 5.2.0 + WebSocket |
| 限流 | 无 | Redis INCR 滑动窗口 + Sentinel |
| 部署 | 单一 jar | Docker Compose / Helm / K8s / Istio |
| 监控 | 无 | Actuator + Prometheus + Grafana |