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
 * 检查项目：(InspectionItems)表实体类
 *
 */
@TableName("`inspection_items`")
@Data
@EqualsAndHashCode(callSuper = false)
public class InspectionItems implements Serializable {

    // InspectionItems编号
    @TableId(value = "inspection_items_id", type = IdType.AUTO)
    private Integer inspection_items_id;

    // 检查项目
    @TableField(value = "`inspection_items`")
    private String inspection_items;
    // 项目费用
    @TableField(value = "`project_cost`")
    private Double project_cost;




















							


	// 更新时间
    @TableField(value = "update_time")
    private Timestamp update_time;

    // 创建时间
    @TableField(value = "create_time")
    private Timestamp create_time;

}
