package com.smarthome.common.enums;

import lombok.Getter;

/**
 * 设备类型枚举
 */
@Getter
public enum DeviceTypeEnum {
    REFRIGERATOR("REFRIGERATOR", "智能冰箱"),
    AIR_CONDITIONER("AIR_CONDITIONER", "智能空调"),
    LIGHT("LIGHT", "智能灯光"),
    CURTAIN("CURTAIN", "智能窗帘"),
    DOOR_LOCK("DOOR_LOCK", "智能门锁");

    private final String code;
    private final String desc;

    DeviceTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    // 根据编码获取枚举
    public static DeviceTypeEnum getByCode(String code) {
        for (DeviceTypeEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }
}