package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.dto.DevicePermissionDTO;
import com.smarthome.pojo.entity.DevicePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备权限Mapper（操作t_device_permission表）
 * BaseMapper已封装了CRUD方法，无需手写SQL
 */
@Mapper // 标记为MyBatis的Mapper接口
public interface DevicePermissionMapper extends BaseMapper<DevicePermission> {
    // 基础CRUD（增删改查）由BaseMapper提供，如insert/selectById/selectList/update等
    // 如需复杂查询，可在此定义方法+手写SQL，例如：
    // @Select("SELECT * FROM t_device_permission WHERE user_id = #{userId} AND device_id = #{deviceId}")
    // DevicePermission selectByUserIdAndDeviceId(@Param("userId") String userId, @Param("deviceId") String deviceId);
}