CREATE TABLE IF NOT EXISTS cheliangxinxi (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  cheliangmingcheng varchar(200) NOT NULL COMMENT '车辆名称',
  cheliangleixing varchar(200) DEFAULT NULL COMMENT '车辆类型',
  pinpai varchar(200) DEFAULT NULL COMMENT '品牌',
  chepaihao varchar(200) NOT NULL COMMENT '车牌号',
  cheliangyanse varchar(200) DEFAULT NULL COMMENT '车辆颜色',
  	ingfangweizhi varchar(200) DEFAULT NULL COMMENT '停放位置',
  cheliangxiangqing longtext COMMENT '车辆详情',
  	oubaoriqi date DEFAULT NULL COMMENT '投保日期',
  daoqiriqi date DEFAULT NULL COMMENT '到期日期',
  
ianjianriqi date DEFAULT NULL COMMENT '年检日期',
  cheliangzhuangkuang varchar(200) DEFAULT '空闲' COMMENT '车辆状况(空闲/占用/维修)',
  	humbsupnum int(11) DEFAULT 0 COMMENT '赞',
  crazilynum int(11) DEFAULT 0 COMMENT '踩',
  PRIMARY KEY (id),
  UNIQUE KEY uk_chepaihao (chepaihao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='车辆信息';
