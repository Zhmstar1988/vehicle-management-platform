package com.vehicle.employee.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 员工 — 表名: yuangong (pinyin from legacy db.sql)
 */
@Data
@TableName("yuangong")
public class YuanGongDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 密码 */
    @TableField("mima")
    private String mima;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
    /** 性别 */
    @TableField("xingbie")
    private String xingbie;
    /** 头像 */
    @TableField("touxiang")
    private String touxiang;
    /** 部门 */
    @TableField("bumen")
    private String bumen;
    /** 手机 */
    @TableField("shouji")
    private String shouji;
    /** 身份证 */
    @TableField("shenfenzheng")
    private String shenfenzheng;
}
