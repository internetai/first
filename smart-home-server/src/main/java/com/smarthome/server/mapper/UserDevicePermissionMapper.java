package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.UserDevicePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户-设备权限Mapper
 */
@Mapper
public interface UserDevicePermissionMapper extends BaseMapper<UserDevicePermission> {
}