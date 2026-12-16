package com.vehicle.auth.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户表 — 表名: users (pinyin from legacy db.sql)
 */
@Data
@TableName("users")
public class UserDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 用户名 */
    @TableField("username")
    private String username;
    /** 密码 */
    @TableField("password")
    private String password;
    /** 角色 */
    @TableField("role")
    private String role;
}
