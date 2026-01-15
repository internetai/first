package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.AirConditioner;
import org.apache.ibatis.annotations.Mapper;

/**
 * 空调Mapper
 */
@Mapper
public interface AirConditionerMapper extends BaseMapper<AirConditioner> {
}