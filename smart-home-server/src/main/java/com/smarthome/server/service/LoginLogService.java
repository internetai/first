package com.smarthome.server.service;

import com.smarthome.pojo.vo.LogQueryVO;

import java.util.Date;
import java.util.List;

/**
 * 登录日志服务接口
 */
public interface LoginLogService {
    /**
     * 查询登录日志
     */
    List<LogQueryVO> listLoginLog(String phone, Date startTime, Date endTime);
}