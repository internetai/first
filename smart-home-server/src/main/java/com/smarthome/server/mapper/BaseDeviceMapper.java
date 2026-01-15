package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.BaseDevice;
import org.apache.ibatis.annotations.Mapper;

/**
 * 基础设备Mapper（MyBatis-Plus自动实现CRUD）
 */
@Mapper
public interface BaseDeviceMapper extends BaseMapper<BaseDevice> {
}