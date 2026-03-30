package com.project.demo.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.io.Serializable;
import java.sql.Timestamp;


/**
 * 救助站点：(RescueSite)表实体类
 *
 */
@TableName("`rescue_site`")
@Data
@EqualsAndHashCode(callSuper = false)
public class RescueSite implements Serializable {

    // RescueSite编号
    @TableId(value = "rescue_site_id", type = IdType.AUTO)
    private Integer rescue_site_id;

    // 站点编号
    @TableField(value = "`site_number`")
    private String site_number;
    // 站点名称
    @TableField(value = "`site_name`")
    private String site_name;
    // 站点类型
    @TableField(value = "`site_type`")
    private String site_type;
    // 开放时间
    @TableField(value = "`opening_hours`")
    private String opening_hours;
    // 站点负责人
    @TableField(value = "`site_owner`")
    private String site_owner;
    // 站点电话
    @TableField(value = "`site_phone`")
    private String site_phone;
    // 历史救助数
    @TableField(value = "`number_of_historical_salvation`")
    private Double number_of_historical_salvation;
    // 站点图片
    @TableField(value = "`site_picture`")
    private String site_picture;
    // 站点物资
    @TableField(value = "`site_materials`")
    private String site_materials;
    // 详细地址
    @TableField(value = "`detailed_address`")
    private String detailed_address;


    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 收容宠物限制次数
	@TableField(value = "containment_information_limit_times")
	private String containment_information_limit_times;
	
							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
