package com.smarthome.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.smarthome.pojo.entity.LoginLog;
import com.smarthome.pojo.vo.LogQueryVO;
import com.smarthome.server.mapper.LoginLogMapper;
import com.smarthome.server.service.LoginLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoginLogServiceImpl implements LoginLogService {
    @Resource
    private LoginLogMapper loginLogMapper;

    @Override
    public List<LogQueryVO> listLoginLog(String phone, Date startTime, Date endTime) {
        LambdaQueryWrapper<LoginLog> wrapper = new LambdaQueryWrapper<LoginLog>()
                .eq(phone != null, LoginLog::getPhone, phone)
                .ge(startTime != null, LoginLog::getLoginTime, startTime)
                .le(endTime != null, LoginLog::getLoginTime, endTime)
                .orderByDesc(LoginLog::getLoginTime);

        List<LoginLog> logList = loginLogMapper.selectList(wrapper);

        return logList.stream().map(log -> {
            LogQueryVO vo = new LogQueryVO();
            vo.setId(log.getId());
            vo.setUserId(log.getUserId());
            vo.setUsername(log.getUsername());
            vo.setOperationType("用户登录");
            vo.setIp(log.getIp());
            vo.setOperationTime(log.getLoginTime());
            vo.setStatus(log.getStatus());
            vo.setErrorMsg(log.getErrorMsg());
            return vo;
        }).collect(Collectors.toList());
    }
}