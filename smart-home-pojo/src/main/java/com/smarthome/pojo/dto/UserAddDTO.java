package com.smarthome.pojo.dto;

import lombok.Data;

/**
 * 新增家庭成员DTO
 */
@Data
public class UserAddDTO {
    private String username;     // 姓名
    private String phone;        // 手机号
    private String password;     // 密码
    private String avatar;       // 头像
    private String roleCode;     // 角色编码
}