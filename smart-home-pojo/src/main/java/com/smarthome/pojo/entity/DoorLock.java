package com.smarthome.pojo.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 门锁设备实体：继承BaseDevice通用字段，补充门锁特有属性
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DoorLock extends BaseDevice {
    /** 门锁状态：0-关闭 1-打开 */
    private Integer lockStatus;

    /** 开锁方式：如"密码/指纹/蓝牙/钥匙" */
    private String unlockMethod;

    /** 剩余电量（百分比） */
    private Integer remainingPower;

    /** 最后开锁时间（格式：yyyy-MM-dd HH:mm:ss） */
    private String lastUnlockTime;

    /** 是否开启反锁：0-否 1-是 */
    private Integer isAntiLock;


    private Integer pwdErrorCount;   // 补充：密码错误次数
}