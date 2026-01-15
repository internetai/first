package com.smarthome.server.service;

import com.smarthome.pojo.vo.LogQueryVO;

import java.util.Date;
import java.util.List;

/**
 * 设备操作日志服务接口
 */
public interface DeviceLogService {
    /**
     * 查询设备操作日志
     */
    List<LogQueryVO> listDeviceLog(String deviceId, Date startTime, Date endTime);
}