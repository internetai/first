package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户-角色关联Mapper
 */
@Mapper
public interface UserRoleMapper extends MyBaseMapper<UserRole> {
}