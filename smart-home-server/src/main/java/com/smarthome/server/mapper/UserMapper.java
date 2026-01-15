package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 家庭成员Mapper
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}