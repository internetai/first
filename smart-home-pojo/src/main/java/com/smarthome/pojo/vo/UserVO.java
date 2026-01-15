package com.smarthome.pojo.vo;

import lombok.Data;

import java.util.List;

/**
 * 家庭成员VO（返回用户信息+关联角色）
 */
@Data
public class UserVO {
    private String userId;       // 用户ID
    private String username;     // 姓名
    private String phone;        // 手机号
    private String avatar;       // 头像
    private String braceletId;   // 绑定的手环ID
    private Integer status;      // 状态（1-正常/0-禁用）
    private List<String> roleCodes; // 角色编码列表
    private List<String> roleNames; // 角色名称列表
}