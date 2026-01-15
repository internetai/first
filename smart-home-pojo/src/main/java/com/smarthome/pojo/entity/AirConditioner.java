package com.smarthome.pojo.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 空调实体类：补充字段及getter/setter
 */
@Data // 自动生成getter/setter
@EqualsAndHashCode(callSuper = true)
public class AirConditioner extends BaseDevice {
    // 补充缺失的字段
    private Integer setTemp;    // 设置温度
    private String runMode;     // 运行模式
    private String windSpeed;   // 风速
    private Integer timingOff;  // 定时关闭（分钟）
}