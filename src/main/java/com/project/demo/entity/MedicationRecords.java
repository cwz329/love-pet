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
 * 用药记录：(MedicationRecords)表实体类
 *
 */
@TableName("`medication_records`")
@Data
@EqualsAndHashCode(callSuper = false)
public class MedicationRecords implements Serializable {

    // MedicationRecords编号
    @TableId(value = "medication_records_id", type = IdType.AUTO)
    private Integer medication_records_id;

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
    // 治疗时间
    @TableField(value = "`treatment_time`")
    private Timestamp treatment_time;
    // 检查项目
    @TableField(value = "`inspection_items`")
    private String inspection_items;
    // 项目费用
    @TableField(value = "`project_cost`")
    private Double project_cost;
    // 检查结果
    @TableField(value = "`inspection_results`")
    private String inspection_results;
    // 记录时间
    @TableField(value = "`recording_time`")
    private Timestamp recording_time;
    // 药品名称
    @TableField(value = "`drug_name`")
    private String drug_name;
    // 用药明细
    @TableField(value = "`medication_details`")
    private String medication_details;




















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
