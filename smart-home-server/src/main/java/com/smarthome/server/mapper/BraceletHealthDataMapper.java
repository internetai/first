package com.smarthome.server.mapper;


import com.smarthome.pojo.entity.BraceletHealthData;
import org.apache.ibatis.annotations.Mapper;

/**
 * 手环健康数据Mapper（MyBatis-Plus）
 */
@Mapper
public interface BraceletHealthDataMapper extends MyBaseMapper<BraceletHealthData> {
    // BaseMapper已提供CRUD方法，无需自定义
}