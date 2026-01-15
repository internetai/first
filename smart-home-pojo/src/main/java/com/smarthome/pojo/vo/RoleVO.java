package com.smarthome.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * 角色VO
 */
@Data
public class RoleVO {
    private String roleCode;     // 角色编码
    private String roleName;     // 角色名称
    private String description;  // 描述
    private List<String> permCodes; // 权限编码列表
    private List<String> permNames; // 权限名称列表
}