CREATE TABLE IF NOT EXISTS weizhangxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  mingcheng varchar(200) NOT NULL COMMENT '名称',
  cheliangmingcheng varchar(200) DEFAULT NULL COMMENT '车辆名称',
  cheliangleixing varchar(200) DEFAULT NULL COMMENT '车辆类型',
  pinpai varchar(200) DEFAULT NULL COMMENT '品牌',
  chepaihao varchar(200) DEFAULT NULL COMMENT '车牌号',
  weizhangmingcheng varchar(200) DEFAULT NULL COMMENT '违章名称',
  weizhangren varchar(200) DEFAULT NULL COMMENT '违章人',
  shifouchuli varchar(200) DEFAULT NULL COMMENT '是否处理',
  chulijieguo longtext COMMENT '处理结果',
  chulishijian date DEFAULT NULL COMMENT '处理时间',
  gonghao varchar(200) DEFAULT NULL COMMENT '工号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='违章信息';
