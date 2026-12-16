# 高可用设计

## SLA 99.95%

- 年停机时间: 4.38h
- AZ 多可用区部署
- PodDisruptionBudget 保证最少副本数

## 熔断矩阵 (Sentinel)

| 服务 | 熔断规则 |
|------|---------|
| gateway | 错误率 > 50% → 熔断 10s |
| auth | RT > 1s 慢调用 |
| vehicle | 错误率 > 30% |
| maintenance | RT > 2s |

## 故障恢复

- Readiness/Liveness Probe 自动重启
- Istio VirtualService 流量切分
- Helm rollback 一键回滚