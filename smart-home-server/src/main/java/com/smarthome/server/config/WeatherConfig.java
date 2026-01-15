package com.smarthome.server.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 天气API配置类：读取配置文件中的天气接口密钥，构建请求URL
 */
@Component
public class WeatherConfig {

    @Value("${weather.amap.key}") // 从application.yml中读取高德地图API密钥
    private String amapKey;

    /**
     * 构建高德地图天气API请求URL
     * @param city 城市名称
     * @return 完整请求URL
     */
    public String buildWeatherUrl(String city) {
        return String.format("https://restapi.amap.com/v3/weather/weatherInfo?city=%s&key=%s&extensions=base",
                city, amapKey);
    }
}