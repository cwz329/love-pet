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
 * 收容信息：(ContainmentInformation)表实体类
 *
 */
@TableName("`containment_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class ContainmentInformation implements Serializable {

    // ContainmentInformation编号
    @TableId(value = "containment_information_id", type = IdType.AUTO)
    private Integer containment_information_id;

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
    // 宠物品种
    @TableField(value = "`pet_breed`")
    private String pet_breed;
    // 收容时间
    @TableField(value = "`containment_time`")
    private Timestamp containment_time;
    // 健康状态
    @TableField(value = "`health_status`")
    private String health_status;
    // 宠物状态
    @TableField(value = "`pet_status`")
    private String pet_status;




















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
