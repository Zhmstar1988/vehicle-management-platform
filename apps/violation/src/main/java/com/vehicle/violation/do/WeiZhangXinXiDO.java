package com.vehicle.violation.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 违章信息 — 表名: weizhangxinxi (pinyin from legacy db.sql)
 */
@Data
@TableName("weizhangxinxi")
public class WeiZhangXinXiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

    /** 名称 */
    @TableField("mingcheng")
    private String mingcheng;
    /** 车辆名称 */
    @TableField("cheliangmingcheng")
    private String cheliangmingcheng;
    /** 车辆类型 */
    @TableField("cheliangleixing")
    private String cheliangleixing;
    /** 品牌 */
    @TableField("pinpai")
    private String pinpai;
    /** 车牌号 */
    @TableField("chepaihao")
    private String chepaihao;
    /** 违章名称 */
    @TableField("weizhangmingcheng")
    private String weizhangmingcheng;
    /** 违章人 */
    @TableField("weizhangren")
    private String weizhangren;
    /** 是否处理 */
    @TableField("shifouchuli")
    private String shifouchuli;
    /** 处理结果 */
    @TableField("chulijieguo")
    private String chulijieguo;
    /** 处理时间 */
    @TableField("chulishijian")
    private LocalDate chulishijian;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
}
