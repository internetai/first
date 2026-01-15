package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.Permission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 权限Mapper
 */
@Mapper
public interface PermissionMapper extends BaseMapper<Permission> {
}