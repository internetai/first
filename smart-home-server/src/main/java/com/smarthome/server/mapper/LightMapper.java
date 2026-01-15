package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.Light;
import org.apache.ibatis.annotations.Mapper;

/**
 * 灯光Mapper
 */
@Mapper
public interface LightMapper extends BaseMapper<Light> {
}