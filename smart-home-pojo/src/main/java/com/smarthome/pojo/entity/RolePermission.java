package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 角色-权限关联实体
 */
@Data
@TableName("t_role_permission")
public class RolePermission {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("role_code")
    private String roleCode;     // 角色编码

    @TableField("perm_code")
    private String permCode;     // 权限编码

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}