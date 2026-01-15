package com.smarthome.pojo.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class DevicePermissionDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    // 必须包含以下字段，才能生成对应的get/set方法
    private String userId;        // 用户ID
    private String deviceId;      // 设备ID（之前可能遗漏）
    private String deviceType;    // 设备类型（之前可能遗漏）
    private String permissionType;// 权限类型
    private String permissionStatus; // 权限状态（之前可能遗漏）
}