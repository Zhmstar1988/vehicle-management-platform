# 数据库设计

## ShardingSphere 5.5.1

- vehicle-service: 4库4表 (ds_0~ds_3, t_cheliangxinxi_0~3) 按 chepaihao 哈希分片
- maintenance-service: 4库16表 (ds_0~ds_3, t_baoyangdengji_0~3 x 4) 按 gonghao 分片

## Seata AT

- 所有参与分布式事务的服务 (maintenance/vehicle/license) 均有 undo_log 表
- data-source-proxy.enabled: true 自动代理数据源
- maintenance-service 为协调者，tx-service-group: vehicle_tx_group

## RPO/RTO

- MySQL: 主从复制 RPO=0 RTO=30s
- Seata: 全局提交超时 30s
- ClickHouse: 异步复制 RPO=5s