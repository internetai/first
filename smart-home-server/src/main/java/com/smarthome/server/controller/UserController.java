package com.smarthome.server.controller;

import com.smarthome.common.annotation.LoginLog;
import com.smarthome.common.annotation.RequirePermission;
import com.smarthome.common.constant.PermissionConstant;
import com.smarthome.common.result.Result;
import com.smarthome.pojo.dto.RoleAssignDTO;
import com.smarthome.pojo.dto.UserAddDTO;
import com.smarthome.pojo.dto.UserLoginDTO;
import com.smarthome.pojo.vo.UserVO;
import com.smarthome.server.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 家庭成员控制器：处理用户登录、新增、角色分配等请求
 */
@RestController
@RequestMapping("/api/user")
public class UserController {
    @Resource
    private UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    @LoginLog
    public Result<Map<String, Object>> login(@RequestBody UserLoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    /**
     * 新增家庭成员
     */
    @PostMapping("/add")
    @RequirePermission(PermissionConstant.USER_MANAGE)
    public Result<String> addUser(@RequestBody UserAddDTO dto) {
        userService.addUser(dto);
        return Result.success("新增家庭成员成功");
    }

    /**
     * 分配角色
     */
    @PostMapping("/assignRole")
    @RequirePermission(PermissionConstant.ROLE_MANAGE)
    public Result<String> assignRole(@RequestBody RoleAssignDTO dto) {
        userService.assignRole(dto);
        return Result.success("角色分配成功");
    }

    /**
     * 查询所有家庭成员
     */
    @GetMapping("/list")
    @RequirePermission(PermissionConstant.USER_MANAGE)
    public Result<List<UserVO>> listUser() {
        return Result.success(userService.listUser());
    }
}