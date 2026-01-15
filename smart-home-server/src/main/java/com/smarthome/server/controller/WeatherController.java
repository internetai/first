package com.smarthome.server.controller;

import com.smarthome.common.annotation.WeatherOperation;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.dto.WeatherQueryDTO;
import com.smarthome.pojo.vo.WeatherVO;
import com.smarthome.server.service.WeatherService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 天气接口控制器：处理天气查询请求
 */
@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    @Resource
    private WeatherService weatherService;

    /**
     * 查询天气
     */
    @PostMapping("/query")
    @WeatherOperation
    public Result<WeatherVO> queryWeather(@RequestBody WeatherQueryDTO dto) {
        return Result.success(weatherService.queryWeather(dto));
    }
}