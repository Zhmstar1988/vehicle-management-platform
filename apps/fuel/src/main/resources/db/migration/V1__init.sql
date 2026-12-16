CREATE TABLE IF NOT EXISTS jiayoudengji (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  ianhao varchar(200) NOT NULL COMMENT '编号',
  mingcheng varchar(200) NOT NULL COMMENT '名称',
  cheliangmingcheng varchar(200) DEFAULT NULL COMMENT '车辆名称',
  pinpai varchar(200) DEFAULT NULL COMMENT '品牌',
  cheliangleixing varchar(200) DEFAULT NULL COMMENT '车辆类型',
  chepaihao varchar(200) DEFAULT NULL COMMENT '车牌号',
  jine int(11) NOT NULL COMMENT '金额',
  apiao varchar(200) DEFAULT NULL COMMENT '发票',
  iqi date DEFAULT NULL COMMENT '日期',
  gonghao varchar(200) DEFAULT NULL COMMENT '工号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (id),
  UNIQUE KEY uk_bianhao (ianhao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='加油登记';
