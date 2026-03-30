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
 * 预约检查：(AppointmentInspection)表实体类
 *
 */
@TableName("`appointment_inspection`")
@Data
@EqualsAndHashCode(callSuper = false)
public class AppointmentInspection implements Serializable {

    // AppointmentInspection编号
    @TableId(value = "appointment_inspection_id", type = IdType.AUTO)
    private Integer appointment_inspection_id;

    // 医院编号
    @TableField(value = "`hospital_number`")
    private String hospital_number;
    // 医院名称
    @TableField(value = "`hospital_name`")
    private String hospital_name;
    // 医院资质
    @TableField(value = "`hospital_qualification`")
    private String hospital_qualification;
    // 工作时间
    @TableField(value = "`working_time`")
    private String working_time;
    // 常规服务
    @TableField(value = "`regular_service`")
    private String regular_service;
    // 特色服务
    @TableField(value = "`featured_services`")
    private String featured_services;
    // 注册用户
    @TableField(value = "`registered_user`")
    private Integer registered_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 宠物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 宠物年龄
    @TableField(value = "`pet_age`")
    private Double pet_age;
    // 宠物类型
    @TableField(value = "`pet_type`")
    private String pet_type;
    // 预约时间
    @TableField(value = "`appointment_time`")
    private Timestamp appointment_time;
    // 预约缘由
    @TableField(value = "`appointment_reason`")
    private String appointment_reason;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;














		// 健康检查限制次数
	@TableField(value = "health_check_limit_times")
	private String health_check_limit_times;
	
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
