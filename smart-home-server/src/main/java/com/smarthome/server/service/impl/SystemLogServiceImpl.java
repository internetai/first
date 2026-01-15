package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.pojo.entity.SystemLog;
import com.smarthome.pojo.vo.LogQueryVO;
import com.smarthome.server.mapper.SystemLogMapper;
import com.smarthome.server.service.SystemLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SystemLogServiceImpl implements SystemLogService {
    @Resource
    private SystemLogMapper systemLogMapper;

    @Override
    public List<LogQueryVO> listSystemLog(String userId, Date startTime, Date endTime) {
        LambdaQueryWrapper<SystemLog> wrapper = new LambdaQueryWrapper<SystemLog>()
                .eq(userId != null, SystemLog::getUserId, userId)
                .ge(startTime != null, SystemLog::getOperationTime, startTime)
                .le(endTime != null, SystemLog::getOperationTime, endTime)
                .orderByDesc(SystemLog::getOperationTime);

        List<SystemLog> logList = systemLogMapper.selectList(wrapper);

        return logList.stream().map(log -> {
            LogQueryVO vo = new LogQueryVO();
            vo.setId(log.getId());
            vo.setUserId(log.getUserId());
            vo.setUsername(log.getUsername());
            vo.setOperationType(log.getOperationType());
            vo.setOperationContent(log.getOperationContent());
            vo.setIp(log.getIp());
            vo.setOperationTime(log.getOperationTime());
            vo.setStatus(log.getStatus());
            return vo;
        }).collect(Collectors.toList());
    }
}