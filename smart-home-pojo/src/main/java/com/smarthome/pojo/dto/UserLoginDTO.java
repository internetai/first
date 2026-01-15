package com.smarthome.pojo.dto;

import lombok.Data;

/**
 * 用户登录DTO
 */
@Data
public class UserLoginDTO {
    private String phone;        // 手机号
    private String password;     // 密码
}