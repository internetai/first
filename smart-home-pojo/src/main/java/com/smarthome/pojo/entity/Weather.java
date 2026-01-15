package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * 天气实体（存储天气数据）
 */
@Data
@TableName("t_weather")
public class Weather {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("city")
    private String city;         // 城市名称

    @TableField("weather")
    private String weather;      // 天气状况（如“晴”）

    @TableField("temperature")
    private Integer temperature; // 温度（℃）

    @TableField("humidity")
    private Integer humidity;    // 湿度（%）

    @TableField("wind")
    private String wind;         // 风力风向

    @TableField("update_time")
    private String updateTime;   // 数据更新时间
}