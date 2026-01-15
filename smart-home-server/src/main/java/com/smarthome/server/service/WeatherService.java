package com.smarthome.server.service;

import com.smarthome.pojo.dto.WeatherQueryDTO;
import com.smarthome.pojo.vo.WeatherVO;

/**
 * 天气服务接口
 */
public interface WeatherService {
    /**
     * 查询天气
     */
    WeatherVO queryWeather(WeatherQueryDTO dto);
}