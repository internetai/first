package com.smarthome.server.service;

import com.smarthome.pojo.vo.LogQueryVO;

import java.util.Date;
import java.util.List;

/**
 * 系统操作日志服务接口
 */
public interface SystemLogService {
    /**
     * 查询系统操作日志
     */
    List<LogQueryVO> listSystemLog(String userId, Date startTime, Date endTime);
}