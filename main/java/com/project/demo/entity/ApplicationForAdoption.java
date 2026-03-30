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
 * 申请领养：(ApplicationForAdoption)表实体类
 *
 */
@TableName("`application_for_adoption`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ApplicationForAdoption implements Serializable {

    // ApplicationForAdoption编号
    @TableId(value = "application_for_adoption_id", type = IdType.AUTO)
    private Integer application_for_adoption_id;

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
    // 申请缘由
    @TableField(value = "`reason_for_application`")
    private String reason_for_application;





    // 审核状态
    @TableField(value = "examine_state")
    private String examine_state;



    // 审核回复
    @TableField(value = "examine_reply")
    private String examine_reply;











		// 领养追踪限制次数
	@TableField(value = "adoption_tracking_limit_times")
	private String adoption_tracking_limit_times;
	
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
