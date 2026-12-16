package com.vehicle.fuel.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 加油登记 — 表名: jiayoudengji (pinyin from legacy db.sql)
 */
@Data
@TableName("jiayoudengji")
public class JiaYouDengJiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 编号 */
    @TableField("bianhao")
    private String bianhao;
    /** 名称 */
    @TableField("mingcheng")
    private String mingcheng;
    /** 车辆名称 */
    @TableField("cheliangmingcheng")
    private String cheliangmingcheng;
    /** 品牌 */
    @TableField("pinpai")
    private String pinpai;
    /** 车辆类型 */
    @TableField("cheliangleixing")
    private String cheliangleixing;
    /** 车牌号 */
    @TableField("chepaihao")
    private String chepaihao;
    /** 金额 */
    @TableField("jine")
    private Integer jine;
    /** 发票 */
    @TableField("fapiao")
    private String fapiao;
    /** 日期 */
    @TableField("riqi")
    private LocalDate riqi;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
}
