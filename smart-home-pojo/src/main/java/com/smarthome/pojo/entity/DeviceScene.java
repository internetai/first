package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 智能场景实体（如“回家模式”“睡眠模式”）
 */
@Data
@TableName("t_device_scene")
public class DeviceScene {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("scene_id")
    private String sceneId;      // 场景唯一标识

    @TableField("scene_name")
    private String sceneName;    // 场景名称

    @TableField("scene_desc")
    private String sceneDesc;    // 场景描述

    @TableField("device_json")
    private String deviceJson;   // 关联设备及指令（JSON格式）

    @TableField("trigger_type")
    private String triggerType;  // 触发类型：MANUAL（手动）/TIME（定时）/HEALTH（健康数据）

    @TableField("trigger_value")
    private String triggerValue; // 触发条件（如“22:00”“心率>120”）

    @TableField("status")
    private Integer status;      // 场景状态：1-启用 0-禁用

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}