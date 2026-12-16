# 架构风格决策

## 决策矩阵

| 问题 | 选择 | 理由 |
|------|------|------|
| 网关 | Spring Cloud Gateway (reactive) | 异步非阻塞，高并发 |
| 注册中心 | Nacos | 同时支持服务发现 + 配置中心 |
| 分布式事务 | Seata AT | 对业务无侵入，自动 undo/redo |
| 消息队列 | RocketMQ 5.x | 事务消息 + 延迟消息 + DLQ |
| 限流 | Redis INCR + Sentinel | 双层保护 |
| 缓存 | Caffeine + Redis | 本地热点 + 分布式 |
| 数据库 | MySQL 8 + ShardingSphere | 分片 + 读写分离 |
| 报表 | ClickHouse | OLAP 列式引擎 |
| 部署 | K8s + Istio | 灰度 + mTLS + 熔断 |

## ADR 001-008

- ADR-001: 使用 Seata AT 而非 TCC (业务无侵入优先)
- ADR-002: 使用 CQRS (写 MySQL 主从 + 读 ClickHouse 宽表)
- ADR-003: API Gateway 统一认证 (JwtAuthFilter order=-100)
- ADR-004: 每个服务独立 Flyway migration (V1__init.sql + V2__seata_undo_log.sql)
- ADR-005: 使用 ShardingSphere 5.5.1 分片而非手动分库 (维护性)
- ADR-006: Maintenance 服务作为 Seata AT 协调者 (业务最复杂)
- ADR-007: Redis DLQ 兜底 + RocketMQ 延迟消息双保险
- ADR-008: Helm 3 + Kustomize 管理多环境部署