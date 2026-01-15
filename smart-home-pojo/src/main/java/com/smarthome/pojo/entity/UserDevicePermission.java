package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 用户-设备权限实体
 */
@Data
@TableName("t_user_device_permission")
public class UserDevicePermission {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private String userId;       // 用户ID

    @TableField("device_id")
    private String deviceId;     // 设备ID

    @TableField("perm_type")
    private String permType;     // 权限类型：VIEW-查看 CONTROL-控制

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}