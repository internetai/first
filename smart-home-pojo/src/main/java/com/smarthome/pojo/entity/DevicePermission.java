package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 设备权限实体（对应数据库t_device_permission表）
 */
@Data
@TableName("t_device_permission")
public class DevicePermission implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;             // 主键ID
    private String userId;       // 用户ID
    private String deviceId;     // 设备ID
    private String deviceType;   // 设备类型（bracelet/light等）
    private String permissionType; // 权限类型（read/write/admin）
    private String permissionStatus; // 权限状态（enable/disable）
}