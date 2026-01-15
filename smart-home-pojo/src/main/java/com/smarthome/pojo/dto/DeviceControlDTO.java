package com.smarthome.pojo.dto;

import lombok.Data;

/**
 * 设备控制请求DTO
 */
@Data
public class DeviceControlDTO {
    private String deviceId;     // 设备ID
    private String deviceType;   // 设备类型
    private String cmdType;      // 指令类型
    private String cmdValue;     // 指令值
}