package com.smarthome.server.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.smarthome.common.exception.BusinessException;
import com.smarthome.pojo.dto.WeatherQueryDTO;
import com.smarthome.pojo.entity.Weather;
import com.smarthome.pojo.vo.WeatherVO;
import com.smarthome.server.config.WeatherConfig;
import com.smarthome.server.mapper.WeatherMapper;
import com.smarthome.server.service.WeatherService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.TimeUnit;

@Service
public class WeatherServiceImpl implements WeatherService {
    @Resource
    private WeatherConfig weatherConfig;
    @Resource
    private RestTemplate restTemplate;
    @Resource
    private WeatherMapper weatherMapper;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public WeatherVO queryWeather(WeatherQueryDTO dto) {
        // 1. 参数校验
        if (!dto.getCity().matches("[\\u4e00-\\u9fa5]+")) {
            throw new BusinessException("城市名称必须为中文");
        }

        // 2. 先查缓存（5分钟过期）
        String cacheKey = "weather:" + dto.getCity();
        WeatherVO cacheVO = (WeatherVO) redisTemplate.opsForValue().get(cacheKey);
        if (cacheVO != null) {
            return cacheVO;
        }

        // 3. 调用高德地图天气API
        String url = weatherConfig.buildWeatherUrl(dto.getCity());
        String response = restTemplate.getForObject(url, String.class);
        JSONObject json = JSON.parseObject(response);

        // 4. 解析返回结果
        assert json != null;
        if (!"1".equals(json.getString("status"))) {
            throw new BusinessException("天气查询失败：" + json.getString("info"));
        }

        JSONObject weatherJson = json.getJSONArray("lives").getJSONObject(0);
        WeatherVO vo = new WeatherVO();
        vo.setCity(weatherJson.getString("city"));
        vo.setWeather(weatherJson.getString("weather"));
        vo.setTemperature(Integer.parseInt(weatherJson.getString("temperature")));
        vo.setHumidity(Integer.parseInt(weatherJson.getString("humidity")));
        vo.setWind(weatherJson.getString("winddirection") + weatherJson.getString("windpower") + "级");
        vo.setUpdateTime(weatherJson.getString("reporttime"));

        // 5. 缓存结果
        redisTemplate.opsForValue().set(cacheKey, vo, 5, TimeUnit.MINUTES);

        // 6. 保存到数据库（可选）
        Weather weather = new Weather();
        weather.setCity(vo.getCity());
        weather.setWeather(vo.getWeather());
        weather.setTemperature(vo.getTemperature());
        weather.setHumidity(vo.getHumidity());
        weather.setWind(vo.getWind());
        weather.setUpdateTime(vo.getUpdateTime());
        weatherMapper.insert(weather);

        return vo;
    }
}