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
 * 义工信息：(VolunteerInformation)表实体类
 *
 */
@TableName("`volunteer_information`")
@Data
@EqualsAndHashCode(callSuper = false)
public class VolunteerInformation implements Serializable {

    // VolunteerInformation编号
    @TableId(value = "volunteer_information_id", type = IdType.AUTO)
    private Integer volunteer_information_id;

    // 注册用户
    @TableField(value = "`registered_user`")
    private Integer registered_user;
    // 用户姓名
    @TableField(value = "`user_name`")
    private String user_name;
    // 用户性别
    @TableField(value = "`user_gender`")
    private String user_gender;
    // 联系方式
    @TableField(value = "`contact_information`")
    private String contact_information;
    // 服务领域
    @TableField(value = "`service_areas`")
    private String service_areas;
    // 参与方式
    @TableField(value = "`ways_of_participation`")
    private String ways_of_participation;
    // 排班安排
    @TableField(value = "`scheduling`")
    private String scheduling;
    // 相关经验
    @TableField(value = "`relevant_experience`")
    private String relevant_experience;
    // 服务记录
    @TableField(value = "`service_records`")
    private String service_records;




















							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
