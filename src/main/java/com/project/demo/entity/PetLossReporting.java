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
 * 宠物挂失：(PetLossReporting)表实体类
 *
 */
@TableName("`pet_loss_reporting`")
@Data
@EqualsAndHashCode(callSuper = false)
public class PetLossReporting implements Serializable {

    // PetLossReporting编号
    @TableId(value = "pet_loss_reporting_id", type = IdType.AUTO)
    private Integer pet_loss_reporting_id;

    // 注册用户
    @TableField(value = "`registered_user`")
    private Integer registered_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 联系方式
    @TableField(value = "`contact_information`")
    private String contact_information;
    // 宠物名称
    @TableField(value = "`pet_name`")
    private String pet_name;
    // 宠物颜色
    @TableField(value = "`pet_color`")
    private String pet_color;
    // 显著特征
    @TableField(value = "`salient_features`")
    private String salient_features;
    // 失物图片
    @TableField(value = "`lost_property_picture`")
    private String lost_property_picture;
    // 走失地点
    @TableField(value = "`lost_location`")
    private String lost_location;
    // 走失说明
    @TableField(value = "`lost_description`")
    private String lost_description;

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
















							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
