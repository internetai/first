package com.smarthome.pojo.vo;

import lombok.Data;

/**
 * 设备详情VO（整合基础设备信息+各设备专属属性）
 */
@Data
public class DeviceVO {
    // 基础设备信息
    private String deviceId;
    private String deviceType;
    private String deviceTypeName; // 设备类型名称（如“空调”）
    private String deviceName;
    private String isOnline;       // 在线状态：“在线”/“离线”
    private String deviceExtInfo;  // 新增：设备扩展信息字段

    // 空调专属属性
    private String acRunMode;      // 运行模式
    private Integer acSetTemp;     // 设置温度
    private String acWindSpeed;    // 风速
    private String acTimingOff;    // 定时关机

    // 窗帘专属属性
    private String curtainOpenPercent; // 开合比例
    private String curtainAutoMode;    // 自动模式

    // 门锁专属属性
    private String doorLockStatus; // 锁状态
    private Integer doorLockPwdErrorCount; // 密码错误次数

    // 灯光专属属性
    private Integer lightBrightness; // 亮度
    private String lightColorTemp;   // 色温
    private String lightSwitchStatus; // 开关状态

    // 冰箱专属属性
    private Integer fridgeColdTemp;    // 冷藏室温度
    private Integer fridgeFreezeTemp;  // 冷冻室温度
    private String fridgeEnergySavingMode; // 节能模式
}