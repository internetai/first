package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.Refrigerator;
import org.apache.ibatis.annotations.Mapper;

/**
 * 冰箱Mapper
 */
@Mapper
public interface RefrigeratorMapper extends BaseMapper<Refrigerator> {
}