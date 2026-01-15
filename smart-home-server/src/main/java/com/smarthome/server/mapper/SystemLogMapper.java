package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.SystemLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 系统日志Mapper
 */
@Mapper
public interface SystemLogMapper extends BaseMapper<SystemLog> {
}