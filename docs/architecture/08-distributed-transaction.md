# 分布式事务 (Seata AT 2.0.0)

## 协调者: maintenance-service

事务名: scheduleMaintenance

### 事务链

`
maintenance @GlobalTransactional(name="scheduleMaintenance")
  ├─ Feign → vehicle-service: checkAvailability() (Seata 分支注册)
  ├─ Feign → license-service: checkValidity() (Seata 分支注册)
  ├─ Feign → notification-service: scheduleNotification() (非 Seata 范围)
  └─ 本地 INSERT baoyangdengji (undo_log 自动写入)
`

### 四问题处理

| 问题 | 解决 |
|------|------|
| 空回滚 | Seata AT 自动处理 (undo_log 中 rollback_info = null) |
| 防悬挂 | Seata 自动检测回滚请求早于分支注册 |
| 业务隔离 | Seata AT 使用 SELECT ... FOR UPDATE (全局锁) |
| 并发 | Seata AT 全局提交锁 |

### 配置要点

- data-source-proxy.enabled: **true** (必须)
- 所有参与者都需要 seata-spring-boot-starter + undo_log
- tx-service-group 协调者与参与者必须相同