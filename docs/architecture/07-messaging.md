# 消息架构 (RocketMQ 5.2.0)

## Topic 清单

| Topic | 生产者 | 消费者 | 用途 |
|-------|-------|-------|------|
| maintenance_schedule | maintenance | notification | 保养调度通知 |
| vehicle_status_change | vehicle | notification | 车辆状态变更 |
| license_expire | license | notification | 证件过期提醒 |
| violation_created | violation | notification | 新违章通知 |
| fuel_alert | fuel | reporting | 加油异常 |

## 延迟等级

- maintenance_schedule: 10s, 1min, 5min
- license_expire: 30d, 7d, 3d, 1d, 0 (立即)

## DLQ

- default 3 次失败后进入 DLQ topic
- ops-service 监控 DLQ 并告警