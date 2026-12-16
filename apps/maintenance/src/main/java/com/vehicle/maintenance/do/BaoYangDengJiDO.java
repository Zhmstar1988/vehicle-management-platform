package com.vehicle.maintenance.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 保养登记 — 表名: baoyangdengji (pinyin from legacy db.sql)
 */
@Data
@TableName("baoyangdengji")
public class BaoYangDengJiDO implements Serializable {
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
    /** 保养内容 */
    @TableField("baoyangneirong")
    private String baoyangneirong;
    /** 保养日期 */
    @TableField("baoyangriqi")
    private LocalDate baoyangriqi;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
}
