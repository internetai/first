package com.smarthome.server.task;

import com.smarthome.pojo.dto.WeatherQueryDTO;
import com.smarthome.server.service.WeatherService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 天气数据同步任务：定时同步指定城市的天气数据到数据库
 */
@Component
public class WeatherSyncTask {
    private static final Logger log = LoggerFactory.getLogger(WeatherSyncTask.class);
    @Resource
    private WeatherService weatherService;
    private final String[] DEFAULT_CITIES = {"北京", "上海", "广州", "深圳", "杭州"}; // 默认同步城市

    // 每30分钟执行一次（同步天气数据）
    @Scheduled(cron = "0 0/30 * * * ?")
    public void syncWeatherData() {
        log.info("开始执行天气数据同步任务");

        // 同步默认城市的天气数据
        for (String city : DEFAULT_CITIES) {
            WeatherQueryDTO dto = new WeatherQueryDTO();
            dto.setCity(city);
            dto.setType("realtime");
            weatherService.queryWeather(dto);
            log.info("城市[{}]天气数据同步完成", city);
        }

        log.info("天气数据同步任务执行完成，共同步{}个城市数据", DEFAULT_CITIES.length);
    }
}