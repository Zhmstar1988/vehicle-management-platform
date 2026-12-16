package com.vehicle.license.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 证件信息 — 表名: zhengjianxinxi (pinyin from legacy db.sql)
 */
@Data
@TableName("zhengjianxinxi")
public class ZhengJianXinXiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
    /** 性别 */
    @TableField("xingbie")
    private String xingbie;
    /** 身份证 */
    @TableField("shenfenzheng")
    private String shenfenzheng;
    /** 手机 */
    @TableField("shouji")
    private String shouji;
    /** 年龄 */
    @TableField("nianling")
    private String nianling;
    /** 准驾车型 */
    @TableField("zhunjiachexing")
    private String zhunjiachexing;
    /** 驾驶证图 */
    @TableField("jiashizhengtu")
    private String jiashizhengtu;
    /** 有效日期 */
    @TableField("youxiaoriqi")
    private LocalDate youxiaoriqi;
    /** 违规内容 */
    @TableField("weiguineirong")
    private String weiguineirong;
}
