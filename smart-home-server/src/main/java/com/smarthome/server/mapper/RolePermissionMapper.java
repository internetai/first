package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.RolePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色-权限关联Mapper
 */
@Mapper
public interface RolePermissionMapper extends MyBaseMapper<RolePermission> {
}