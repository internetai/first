package com.smarthome.pojo.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 冰箱设备实体：继承BaseDevice通用字段，补充冰箱特有属性
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class Refrigerator extends BaseDevice {
    /** 冰箱总开关：0-关闭 1-打开 */
    private Integer powerStatus;

    /** 冷藏层温度（单位：℃，范围2~8） */
    private Integer coldStorageTemp;

    /** 冷冻层温度（单位：℃，范围-24~-18） */
    private Integer freezerTemp;

    /** 保鲜层温度（单位：℃，范围0~5） */
    private Integer freshKeepingTemp;

    /** 门状态：0-关闭 1-打开 */
    private Integer doorStatus;

    /** 剩余存储空间（百分比） */
    private Integer remainingStorage;

    /** 节能模式：0-关闭 1-开启 */
    private Integer energySavingMode;
}