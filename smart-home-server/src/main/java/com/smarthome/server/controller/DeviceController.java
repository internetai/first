package com.smarthome.server.controller;

import com.smarthome.common.annotation.DeviceOperation;
import com.smarthome.common.annotation.RequirePermission;
import com.smarthome.common.constant.PermissionConstant;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.dto.DeviceControlDTO;
import com.smarthome.pojo.vo.DeviceVO;
import com.smarthome.server.service.DeviceManagerService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 设备接口控制器：处理设备控制、查询请求
 */
@RestController
@RequestMapping("/api/device")
public class DeviceController {
    @Resource
    private DeviceManagerService deviceManagerService;

    /**
     * 控制设备
     */
    @PostMapping("/control")
    @DeviceOperation
    @RequirePermission(PermissionConstant.DEVICE_CONTROL)
    public Result<String> controlDevice(@RequestBody DeviceControlDTO dto) {
        deviceManagerService.controlDevice(dto);
        return Result.success("设备控制成功");
    }

    /**
     * 查询所有设备
     */
    @GetMapping("/list")
    @RequirePermission(PermissionConstant.DEVICE_VIEW)
    public Result<List<DeviceVO>> listDevice() {
        return Result.success(deviceManagerService.listDevice());
    }

    /**
     * 查询单台设备详情
     */
    @GetMapping("/detail")
    @RequirePermission(PermissionConstant.DEVICE_VIEW)
    public Result<DeviceVO> getDeviceDetail(@RequestParam String deviceId) {
        return Result.success(deviceManagerService.getDeviceDetail(deviceId));
    }
}