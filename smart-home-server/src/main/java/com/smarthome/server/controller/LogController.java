package com.smarthome.server.controller;

import com.smarthome.common.annotation.RequirePermission;
import com.smarthome.common.constant.PermissionConstant;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.vo.LogQueryVO;
import com.smarthome.server.service.DeviceLogService;
import com.smarthome.server.service.LoginLogService;
import com.smarthome.server.service.SystemLogService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

/**
 * 日志查询控制器：处理设备/系统/登录日志的查询请求
 */
@RestController
@RequestMapping("/api/log")
public class LogController {
    @Resource
    private DeviceLogService deviceLogService;
    @Resource
    private SystemLogService systemLogService;
    @Resource
    private LoginLogService loginLogService;

    /**
     * 查询设备操作日志
     */
    @GetMapping("/device")
    @RequirePermission(PermissionConstant.LOG_VIEW)
    public Result<List<LogQueryVO>> listDeviceLog(
            @RequestParam(required = false) String deviceId,
            @RequestParam(required = false) Date startTime,
            @RequestParam(required = false) Date endTime) {
        return Result.success(deviceLogService.listDeviceLog(deviceId, startTime, endTime));
    }

    /**
     * 查询系统操作日志
     */
    @GetMapping("/system")
    @RequirePermission(PermissionConstant.LOG_VIEW)
    public Result<List<LogQueryVO>> listSystemLog(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) Date startTime,
            @RequestParam(required = false) Date endTime) {
        return Result.success(systemLogService.listSystemLog(userId, startTime, endTime));
    }

    /**
     * 查询登录日志
     */
    @GetMapping("/login")
    @RequirePermission(PermissionConstant.LOG_VIEW)
    public Result<List<LogQueryVO>> listLoginLog(
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Date startTime,
            @RequestParam(required = false) Date endTime) {
        return Result.success(loginLogService.listLoginLog(phone, startTime, endTime));
    }
}