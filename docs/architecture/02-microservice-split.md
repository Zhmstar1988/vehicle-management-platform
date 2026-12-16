# 微服务拆分

## 限界上下文 (Bounded Context)

根据原始单体 12 张表，按业务领域拆分为 12 个微服务：

| 服务 | 端口 | 表 (pinyin) | 职责 |
|------|------|------------|------|
| gateway | 8080 | - | 路由 + JWT 认证 + 限流 + Sentinel |
| auth | 8081 | users, token | 登录 + JWT 签发/验证 + RBAC |
| employee | 8082 | yuangong, yewudanju | 员工管理 + 业务单据 + 审核 |
| vehicle | 8083 | cheliangxinxi | 车辆信息 + ShardingSphere 4库4表 + Caffeine+Redis 缓存 |
| license | 8084 | zhengjianxinxi | 驾驶证/行驶证/年检 + Redis TTL 过期提醒 |
| maintenance | 8085 | baoyangdengji, weixiudengji | 保养/维修 + **Seata AT 协调者** + 状态机 + 4库16表 |
| accident | 8086 | shigudengji | 事故登记 |
| violation | 8087 | weizhangxinxi | 违章记录 |
| fuel | 8088 | jiayoudengji | 加油登记 |
| reporting | 8089 | ClickHouse 宽表 | 聚合报表 + Excel MinIO 导出 |
| notification | 8090 | - | RocketMQ 异步 + WebSocket + DLQ |
| ops | 8091 | config | 健康检查 + 紧急停服 + 配置管理 |