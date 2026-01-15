package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.DeviceOperationLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备操作日志Mapper
 */
@Mapper
public interface DeviceOperationLogMapper extends BaseMapper<DeviceOperationLog> {
}