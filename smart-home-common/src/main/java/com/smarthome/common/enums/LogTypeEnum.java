package com.smarthome.common.enums;

import lombok.Getter;

/**
 * 日志类型枚举
 */
@Getter
public enum LogTypeEnum {
    DEVICE_OPERATION("DEVICE_OPERATION", "设备操作日志"),
    SYSTEM_OPERATION("SYSTEM_OPERATION", "系统操作日志"),
    LOGIN_OPERATION("LOGIN_OPERATION", "登录日志");

    private final String code;
    private final String desc;

    LogTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}