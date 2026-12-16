package com.vehicle.auth.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * token表 — 表名: token (pinyin from legacy db.sql)
 */
@Data
@TableName("token")
public class TokenDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 用户id */
    @TableField("userid")
    private Long userid;
    /** 用户名 */
    @TableField("username")
    private String username;
    /** 表名 */
    @TableField("tablename")
    private String tablename;
    /** 角色 */
    @TableField("role")
    private String role;
    /** 密码 */
    @TableField("token")
    private String token;
    /** 过期时间 */
    @TableField("expiratedtime")
    private LocalDateTime expiratedtime;
}
