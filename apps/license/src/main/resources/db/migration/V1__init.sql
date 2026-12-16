CREATE TABLE IF NOT EXISTS zhengjianxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  gonghao varchar(200) DEFAULT NULL COMMENT '工号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  
ianling varchar(200) DEFAULT NULL COMMENT '年龄',
  zhunjiachexing varchar(200) DEFAULT NULL COMMENT '准驾车型',
  jiashizhengtu varchar(200) DEFAULT NULL COMMENT '驾驶证图',
  youxiaoriqi date DEFAULT NULL COMMENT '有效日期',
  weiguineirong longtext COMMENT '违规内容',
  PRIMARY KEY (id),
  KEY idx_gonghao (gonghao),
  KEY idx_youxiaoriqi (youxiaoriqi)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='证件信息';
