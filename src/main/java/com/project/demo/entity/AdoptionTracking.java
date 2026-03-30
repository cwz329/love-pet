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
 * 领养追踪：(AdoptionTracking)表实体类
 *
 */
@TableName("`adoption_tracking`")
@Data
@EqualsAndHashCode(callSuper = false)
public class AdoptionTracking implements Serializable {

    // AdoptionTracking编号
    @TableId(value = "adoption_tracking_id", type = IdType.AUTO)
    private Integer adoption_tracking_id;

    // 宠物编号
    @TableField(value = "`pet_number`")
    private String pet_number;
    // 宠物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 宠物年龄
    @TableField(value = "`pet_age`")
    private Double pet_age;
    // 宠物品种
    @TableField(value = "`pet_breed`")
    private String pet_breed;
    // 领养状态
    @TableField(value = "`adoption_status`")
    private String adoption_status;
    // 健康状况
    @TableField(value = "`health_status`")
    private String health_status;
    // 注册用户
    @TableField(value = "`registered_user`")
    private Integer registered_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 申请时间
    @TableField(value = "`application_time`")
    private Timestamp application_time;
    // 回访时间
    @TableField(value = "`return_visit_time`")
    private Timestamp return_visit_time;
    // 回访方式
    @TableField(value = "`return_visit_method`")
    private String return_visit_method;
    // 回访内容
    @TableField(value = "`return_visit_content`")
    private String return_visit_content;
    // 问题反馈
    @TableField(value = "`question_feedback`")
    private String question_feedback;




















				// 来源表
	@TableField(value = "source_table")
	private String source_table;
	
	// 来源ID
	@TableField(value = "source_id")
	private Integer source_id;
	
	// 来源用户ID
	@TableField(value = "source_user_id")
	private Integer source_user_id;
					


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
