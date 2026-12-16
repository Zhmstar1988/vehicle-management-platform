# 数据建模

## ER 关系

- yuangong (员工) 1 → N yewudanju (业务单据) [gonghao]
- cheliangxinxi (车辆) 被 baoyangdengji / weixiudengji / jiayoudengji / shigudengji / weizhangxinxi 引用 (cheliangmingcheng + chepaihao)
- zhengjianxinxi (证件) 关联 yuangong (gonghao)
- maintenance 作为 Seata AT 协调者同时操作 baoyangdengji + 调用 vehicle-service + license-service

## CQRS

- 命令侧 (MySQL): 各服务独立库
- 查询侧 (ClickHouse): reporting-service 宽表聚合 12 张表数据

## 多租户

当前版本单租户，future extension 在 Gateway 注入 X-Tenant-Id Header。