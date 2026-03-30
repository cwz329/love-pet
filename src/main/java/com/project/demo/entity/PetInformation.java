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
 * 宠物信息：(PetInformation)表实体类
 *
 */
@TableName("`pet_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetInformation implements Serializable {

    // PetInformation编号
    @TableId(value = "pet_information_id", type = IdType.AUTO)
    private Integer pet_information_id;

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
    // 外观特征
    @TableField(value = "`appearance_features`")
    private String appearance_features;
    // 健康状况
    @TableField(value = "`health_status`")
    private String health_status;
    // 疫苗信息
    @TableField(value = "`vaccine_information`")
    private String vaccine_information;
    // 宠物图片
    @TableField(value = "`pet_pictures`")
    private String pet_pictures;
    // 详细说明
    @TableField(value = "`detailed_description`")
    private String detailed_description;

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















		// 申请领养限制次数
	@TableField(value = "application_for_adoption_limit_times")
	private String application_for_adoption_limit_times;
	
							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
