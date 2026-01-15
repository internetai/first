package com.smarthome.pojo.vo;

import lombok.Data;

/**
 * 天气详情VO（返回前端的天气数据）
 */
@Data
public class WeatherVO {
    private String city;         // 城市名称
    private String weather;      // 天气状况（如“晴”）
    private Integer temperature; // 温度（℃）
    private Integer humidity;    // 湿度（%）
    private String wind;         // 风力风向
    private String updateTime;   // 数据更新时间
}