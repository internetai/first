package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 家庭成员实体
 */
@Data
@TableName("t_user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private String userId;       // 用户唯一标识

    @TableField("username")
    private String username;     // 姓名

    @TableField("phone")
    private String phone;        // 手机号

    @TableField("password")
    private String password;     // 加密密码

    @TableField("avatar")
    private String avatar;       // 头像

    @TableField("bracelet_id")
    private String braceletId;   // 绑定的手环ID

    @TableField("status")
    private Integer status;      // 状态：1-正常 0-禁用

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}