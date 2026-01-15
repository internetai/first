package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 基础设备实体（所有设备的公共信息）
 */
@Data
@TableName("t_base_device")
public class BaseDevice {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("device_id")
    private String deviceId;     // 设备唯一标识

    @TableField("device_type")
    private String deviceType;   // 设备类型（对应DeviceTypeEnum）

    @TableField("device_name")
    private String deviceName;   // 设备名称

    @TableField("is_online")
    private Integer isOnline;    // 是否在线：1-是 0-否

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}