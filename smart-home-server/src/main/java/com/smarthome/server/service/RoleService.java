package com.smarthome.server.service;

import com.smarthome.pojo.entity.Role;
import com.smarthome.pojo.vo.RoleVO;

import java.util.List;

/**
 * 角色服务接口
 */
public interface RoleService {
    /**
     * 创建角色
     */
    void createRole(Role role);

    /**
     * 为角色分配权限
     */
    void assignPermission(String roleCode, List<String> permCodes);

    /**
     * 查询所有角色
     */
    List<RoleVO> listRole();
}