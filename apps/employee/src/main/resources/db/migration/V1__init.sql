CREATE TABLE IF NOT EXISTS yuangong (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  gonghao varchar(200) NOT NULL COMMENT '工号',
  mima varchar(200) NOT NULL COMMENT '密码',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  xingbie varchar(200) DEFAULT NULL COMMENT '性别',
  	ouxiang varchar(200) DEFAULT NULL COMMENT '头像',
  umen varchar(200) DEFAULT NULL COMMENT '部门',
  shouji varchar(200) DEFAULT NULL COMMENT '手机',
  shenfenzheng varchar(200) DEFAULT NULL COMMENT '身份证',
  PRIMARY KEY (id),
  UNIQUE KEY uk_gonghao (gonghao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工';

CREATE TABLE IF NOT EXISTS yewudanju (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  ianhao varchar(200) DEFAULT NULL COMMENT '编号',
  mingcheng varchar(200) NOT NULL COMMENT '名称',
  yewuleixing varchar(200) DEFAULT NULL COMMENT '业务类型',
  cheliangmingcheng varchar(200) DEFAULT NULL COMMENT '车辆名称',
  cheliangleixing varchar(200) DEFAULT NULL COMMENT '车辆类型',
  pinpai varchar(200) DEFAULT NULL COMMENT '品牌',
  chepaihao varchar(200) DEFAULT NULL COMMENT '车牌号',
  yewuneirong longtext COMMENT '业务内容',
  gonghao varchar(200) DEFAULT NULL COMMENT '工号',
  xingming varchar(200) DEFAULT NULL COMMENT '姓名',
  sfsh varchar(200) DEFAULT '否' COMMENT '是否审核',
  shhf longtext COMMENT '审核回复',
  PRIMARY KEY (id),
  UNIQUE KEY uk_bianhao (ianhao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务单据';
