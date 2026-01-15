package com.smarthome.server.controller;

import com.smarthome.common.annotation.RequirePermission;
import com.smarthome.common.constant.PermissionConstant;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.entity.Role;
import com.smarthome.pojo.vo.RoleVO;
import com.smarthome.server.service.RoleService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理控制器：处理角色创建、权限分配请求
 */
@RestController
@RequestMapping("/api/role")
public class RoleController {
    @Resource
    private RoleService roleService;

    /**
     * 创建角色
     */
    @PostMapping("/create")
    @RequirePermission(PermissionConstant.ROLE_MANAGE)
    public Result<String> createRole(@RequestBody Role role) {
        roleService.createRole(role);
        return Result.success("角色创建成功");
    }

    /**
     * 角色分配权限
     */
    @PostMapping("/assignPerm")
    @RequirePermission(PermissionConstant.ROLE_MANAGE)
    public Result<String> assignPermission(@RequestParam String roleCode, @RequestParam List<String> permCodes) {
        roleService.assignPermission(roleCode, permCodes);
        return Result.success("权限分配成功");
    }

    /**
     * 查询所有角色
     */
    @GetMapping("/list")
    @RequirePermission(PermissionConstant.ROLE_MANAGE)
    public Result<List<RoleVO>> listRole() {
        return Result.success(roleService.listRole());
    }
}