CREATE TABLE IF NOT EXISTS shigudengji (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  cheliangmingcheng varchar(200) DEFAULT NULL COMMENT '车辆名称',
  pinpai varchar(200) DEFAULT NULL COMMENT '品牌',
  chepaihao varchar(200) DEFAULT NULL COMMENT '车牌号',
  ashengriqi date DEFAULT NULL COMMENT '发生日期',
  shigudidian varchar(200) DEFAULT NULL COMMENT '事故地点',
  zerenguishu varchar(200) DEFAULT NULL COMMENT '责任归属',
  shiguyuanyin longtext COMMENT '事故原因',
  xijiechuli longtext COMMENT '细节处理',
  dengjishijian date DEFAULT NULL COMMENT '登记时间',
  gonghao varchar(200) DEFAULT NULL COMMENT '工号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='事故登记';
