package com.smarthome.server.service;

import com.smarthome.pojo.entity.Permission;

/**
 * 权限服务接口
 */
public interface PermissionService {
    /**
     * 创建权限
     */
    void createPermission(Permission permission);
}