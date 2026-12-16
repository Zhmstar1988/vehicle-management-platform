package com.vehicle.accident.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 事故登记 — 表名: shigudengji (pinyin from legacy db.sql)
 */
@Data
@TableName("shigudengji")
public class ShiGuDengJiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 车辆名称 */
    @TableField("cheliangmingcheng")
    private String cheliangmingcheng;
    /** 品牌 */
    @TableField("pinpai")
    private String pinpai;
    /** 车牌号 */
    @TableField("chepaihao")
    private String chepaihao;
    /** 发生日期 */
    @TableField("fashengriqi")
    private LocalDate fashengriqi;
    /** 事故地点 */
    @TableField("shigudidian")
    private String shigudidian;
    /** 责任归属 */
    @TableField("zerenguishu")
    private String zerenguishu;
    /** 事故原因 */
    @TableField("shiguyuanyin")
    private String shiguyuanyin;
    /** 细节处理 */
    @TableField("xijiechuli")
    private String xijiechuli;
    /** 登记时间 */
    @TableField("dengjishijian")
    private LocalDate dengjishijian;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
}
