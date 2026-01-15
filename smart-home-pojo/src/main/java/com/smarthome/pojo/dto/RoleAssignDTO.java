package com.smarthome.pojo.dto;

import lombok.Data;

import java.util.List;

/**
 * 角色分配DTO
 */
@Data
public class RoleAssignDTO {
    private String userId;       // 用户ID
    private List<String> roleCodes; // 角色编码列表
}