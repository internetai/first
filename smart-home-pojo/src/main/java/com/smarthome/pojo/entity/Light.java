package com.smarthome.pojo.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 灯光设备实体：继承BaseDevice通用字段，补充灯光特有属性
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class Light extends BaseDevice {
    /** 灯光状态：0-关闭 1-打开 */
    private Integer lightStatus;

    /** 亮度（0-100） */
    private Integer brightness;

    /** 色温（单位：K，如2700K暖光/6500K冷光） */
    private Integer colorTemperature;

    /** 灯光模式：如"常亮/渐变/呼吸/闪烁" */
    private String lightMode;

    /** 是否开启自动调光：0-否 1-是 */
    private Integer isAutoAdjust;
}