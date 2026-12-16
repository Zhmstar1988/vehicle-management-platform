-- Flyway V1: auth-service init (from legacy db.sql)

CREATE TABLE IF NOT EXISTS 	oken (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  userid bigint(20) NOT NULL COMMENT '用户id',
  username varchar(100) NOT NULL COMMENT '用户名',
  	ablename varchar(100) DEFAULT NULL COMMENT '表名',
  ole varchar(100) DEFAULT NULL COMMENT '角色',
  	oken varchar(200) NOT NULL COMMENT '密码',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  expiratedtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='token表';

CREATE TABLE IF NOT EXISTS users (
  id bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  username varchar(100) NOT NULL COMMENT '用户名',
  password varchar(100) NOT NULL COMMENT '密码',
  ole varchar(100) DEFAULT '管理员' COMMENT '角色',
  ddtime timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- Default admin user
INSERT INTO users (username, password, ole) VALUES ('admin', 'admin', '管理员')
  ON DUPLICATE KEY UPDATE username=username;
