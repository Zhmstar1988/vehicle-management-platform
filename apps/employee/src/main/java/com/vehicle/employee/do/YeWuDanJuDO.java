package com.vehicle.employee.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 业务单据 — 表名: yewudanju (pinyin from legacy db.sql)
 */
@Data
@TableName("yewudanju")
public class YeWuDanJuDO implements Serializable {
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
    /** 业务类型 */
    @TableField("yewuleixing")
    private String yewuleixing;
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
    /** 业务内容 */
    @TableField("yewuneirong")
    private String yewuneirong;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
    /** 是否审核 */
    @TableField("sfsh")
    private String sfsh;
    /** 审核回复 */
    @TableField("shhf")
    private String shhf;
}
