package com.smarthome.common.enums;

import lombok.Getter;

/**
 * 手环健康数据枚举
 */
@Getter
public enum HealthDataEnum {
    HEART_RATE("HEART_RATE", "心率"),
    STEP_COUNT("STEP_COUNT", "步数"),
    SLEEP_TIME("SLEEP_TIME", "睡眠时长"),
    BODY_TEMP("BODY_TEMP", "体温"),
    BLOOD_PRESSURE("BLOOD_PRESSURE", "血压");

    private final String code;
    private final String desc;

    HealthDataEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}