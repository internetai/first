package com.smarthome.server.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smarthome.pojo.entity.LoginLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 登录日志Mapper
 */
@Mapper
public interface LoginLogMapper extends BaseMapper<LoginLog> {
}