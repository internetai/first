package com.smarthome.server.controller;

import com.smarthome.common.annotation.RequirePermission;
import com.smarthome.common.constant.PermissionConstant;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.entity.Permission;
import com.smarthome.server.service.PermissionService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 权限管理控制器：处理权限创建请求
 */
@RestController
@RequestMapping("/api/permission")
public class PermissionController {
    @Resource
    private PermissionService permissionService;

    /**
     * 创建权限
     */
    @PostMapping("/create")
    @RequirePermission(PermissionConstant.ROLE_MANAGE)
    public Result<String> createPermission(@RequestBody Permission permission) {
        permissionService.createPermission(permission);
        return Result.success("权限创建成功");
    }
}