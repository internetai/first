package com.smarthome.common.enums;

import lombok.Getter;

/**
 * 设备指令枚举
 */
@Getter
public enum DeviceCmdEnum {
    // 冰箱指令
    FRIDGE_TEMP("FRIDGE_TEMP", "冰箱调温", DeviceTypeEnum.REFRIGERATOR),
    // 空调指令
    AC_MODE("AC_MODE", "空调模式", DeviceTypeEnum.AIR_CONDITIONER),
    AC_TEMP("AC_TEMP", "空调调温", DeviceTypeEnum.AIR_CONDITIONER),
    // 灯光指令
    LIGHT_BRIGHTNESS("LIGHT_BRIGHTNESS", "灯光亮度", DeviceTypeEnum.LIGHT),
    LIGHT_SWITCH("LIGHT_SWITCH", "灯光开关", DeviceTypeEnum.LIGHT),
    // 通用指令
    COMMON_SWITCH("COMMON_SWITCH", "设备开关", null);

    private final String code;
    private final String desc;
    private final DeviceTypeEnum deviceType;

    DeviceCmdEnum(String code, String desc, DeviceTypeEnum deviceType) {
        this.code = code;
        this.desc = desc;
        this.deviceType = deviceType;
    }

    // 根据编码获取枚举
    public static DeviceCmdEnum getByCode(String code) {
        for (DeviceCmdEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }
}