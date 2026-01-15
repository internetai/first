package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.pojo.entity.DeviceOperationLog;
import com.smarthome.pojo.vo.LogQueryVO;
import com.smarthome.server.mapper.DeviceOperationLogMapper;
import com.smarthome.server.service.DeviceLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceLogServiceImpl implements DeviceLogService {
    @Resource
    private DeviceOperationLogMapper deviceOperationLogMapper;

    @Override
    public List<LogQueryVO> listDeviceLog(String deviceId, Date startTime, Date endTime) {
        // 构建查询条件
        LambdaQueryWrapper<DeviceOperationLog> wrapper = new LambdaQueryWrapper<DeviceOperationLog>()
                .eq(deviceId != null, DeviceOperationLog::getDeviceId, deviceId)
                .ge(startTime != null, DeviceOperationLog::getOperationTime, startTime)
                .le(endTime != null, DeviceOperationLog::getOperationTime, endTime)
                .orderByDesc(DeviceOperationLog::getOperationTime);

        // 查询日志
        List<DeviceOperationLog> logList = deviceOperationLogMapper.selectList(wrapper);

        // 转换为VO
        return logList.stream().map(log -> {
            LogQueryVO vo = new LogQueryVO();
            vo.setId(log.getId());
            vo.setUserId(log.getOperator());
            vo.setOperationType(log.getOperationType());
            vo.setOperationContent(log.getOperationContent());
            vo.setIp(log.getIp());
            vo.setOperationTime(log.getOperationTime());
            vo.setStatus(log.getStatus());
            vo.setErrorMsg(log.getErrorMsg());
            return vo;
        }).collect(Collectors.toList());
    }
}