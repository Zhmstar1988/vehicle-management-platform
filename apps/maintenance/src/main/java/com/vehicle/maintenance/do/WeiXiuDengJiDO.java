package com.vehicle.maintenance.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 维修登记 — 表名: weixiudengji (pinyin from legacy db.sql)
 */
@Data
@TableName("weixiudengji")
public class WeiXiuDengJiDO implements Serializable {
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
    /** 维修内容 */
    @TableField("weixiuneirong")
    private String weixiuneirong;
    /** 维修日期 */
    @TableField("weixiuriqi")
    private LocalDate weixiuriqi;
    /** 工号 */
    @TableField("gonghao")
    private String gonghao;
    /** 姓名 */
    @TableField("xingming")
    private String xingming;
}
