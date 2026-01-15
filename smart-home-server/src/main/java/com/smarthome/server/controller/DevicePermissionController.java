package com.smarthome.server.controller;

import com.smarthome.pojo.dto.DevicePermissionDTO;
import com.smarthome.server.service.DevicePermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/device/permission")  // 从/device/permission改为/api/device/permission
public class DevicePermissionController {

    @Autowired
    private DevicePermissionService permissionService;

    // 接口路径变为 /api/device/permission/assign
    @PostMapping("/assign")
    public boolean assignPermission(@RequestBody DevicePermissionDTO permissionDTO) {
        return permissionService.assignDevicePermission(permissionDTO);
    }

    // 接口路径变为 /api/device/permission/query
    @GetMapping("/query")
    public DevicePermissionDTO queryPermission(
            @RequestParam String userId,
            @RequestParam String deviceId) {
        return permissionService.queryDevicePermission(userId, deviceId);
    }

    // 接口路径变为 /api/device/permission/update/status
    @PutMapping("/update/status")
    public boolean updatePermissionStatus(@RequestBody DevicePermissionDTO permissionDTO) {
        return permissionService.updatePermissionStatus(permissionDTO);
    }
}
