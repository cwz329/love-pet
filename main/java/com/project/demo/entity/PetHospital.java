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
 * 宠物医院：(PetHospital)表实体类
 *
 */
@TableName("`pet_hospital`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetHospital implements Serializable {

    // PetHospital编号
    @TableId(value = "pet_hospital_id", type = IdType.AUTO)
    private Integer pet_hospital_id;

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
    // 医院电话
    @TableField(value = "`hospital_phone`")
    private String hospital_phone;
    // 地址信息
    @TableField(value = "`address_information`")
    private String address_information;
    // 医院图片
    @TableField(value = "`hospital_pictures`")
    private String hospital_pictures;
    // 常规服务
    @TableField(value = "`regular_service`")
    private String regular_service;
    // 特色服务
    @TableField(value = "`featured_services`")
    private String featured_services;
    // 医院介绍
    @TableField(value = "`hospital_introduction`")
    private String hospital_introduction;

    // 点击数
    @TableField(value = "hits")
    private Integer hits;

    // 点赞数
    @TableField(value = "praise_len")
    private Integer praise_len;

    // 收藏数
    @TableField(value = "collect_len")
    private Integer collect_len;

    // 评论数
    @TableField(value = "comment_len")
    private Integer comment_len;















		// 预约检查限制次数
	@TableField(value = "appointment_inspection_limit_times")
	private String appointment_inspection_limit_times;
	
							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
