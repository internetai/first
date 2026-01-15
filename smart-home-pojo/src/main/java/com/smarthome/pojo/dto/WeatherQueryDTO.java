package com.smarthome.pojo.dto;

import lombok.Data;

/**
 * 天气查询请求DTO
 */
@Data
public class WeatherQueryDTO {
    private String city;         // 城市名称
    private String type;         // 查询类型（realtime/forecast）
}