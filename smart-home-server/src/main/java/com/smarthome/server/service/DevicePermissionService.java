package com.smarthome.server.service;

import com.smarthome.pojo.dto.DevicePermissionDTO;

/**
 * 设备权限业务接口
 */
public interface DevicePermissionService {

    /**
     * 为用户分配设备权限
     * @param permissionDTO 设备权限DTO（封装用户、设备、权限信息）
     * @return 分配结果（true-成功，false-失败）
     */
    boolean assignDevicePermission(DevicePermissionDTO permissionDTO);

    /**
     * 查询用户对指定设备的权限
     * @param userId 用户ID
     * @param deviceId 设备ID
     * @return 设备权限DTO（包含权限类型、状态等）
     */
    DevicePermissionDTO queryDevicePermission(String userId, String deviceId);

    /**
     * 修改设备权限状态（启用/禁用）
     * @param permissionDTO 设备权限DTO
     * @return 修改结果
     */
    boolean updatePermissionStatus(DevicePermissionDTO permissionDTO);
}