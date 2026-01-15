package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.Bracelet;
import org.apache.ibatis.annotations.Mapper;

/**
 * 手环设备Mapper
 */
@Mapper
public interface BraceletMapper extends BaseMapper<Bracelet> {
}