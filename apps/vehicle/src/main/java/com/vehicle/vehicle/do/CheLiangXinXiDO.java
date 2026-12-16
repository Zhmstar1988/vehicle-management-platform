package com.vehicle.vehicle.do;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆信息 — 表名: cheliangxinxi (pinyin from legacy db.sql)
 */
@Data
@TableName("cheliangxinxi")
public class CheLiangXinXiDO implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("addtime")
    private LocalDateTime addtime;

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
    /** 车辆颜色 */
    @TableField("cheliangyanse")
    private String cheliangyanse;
    /** 停放位置 */
    @TableField("tingfangweizhi")
    private String tingfangweizhi;
    /** 车辆详情 */
    @TableField("cheliangxiangqing")
    private String cheliangxiangqing;
    /** 投保日期 */
    @TableField("toubaoriqi")
    private LocalDate toubaoriqi;
    /** 到期日期 */
    @TableField("daoqiriqi")
    private LocalDate daoqiriqi;
    /** 年检日期 */
    @TableField("nianjianriqi")
    private LocalDate nianjianriqi;
    /** 车辆状态 */
    @TableField("cheliangzhuangkuang")
    private String cheliangzhuangkuang;
    /** 赞 */
    @TableField("thumbsupnum")
    private Integer thumbsupnum;
    /** 踩 */
    @TableField("crazilynum")
    private Integer crazilynum;
}
