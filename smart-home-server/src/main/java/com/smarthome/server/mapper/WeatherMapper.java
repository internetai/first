package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.Weather;
import org.apache.ibatis.annotations.Mapper;

/**
 * 天气Mapper
 */
@Mapper
public interface WeatherMapper extends BaseMapper<Weather> {
}