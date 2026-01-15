package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 智能手环实体（手环设备信息）
 */
@Data
@TableName("t_bracelet")
public class Bracelet {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("bracelet_id")
    private String braceletId;   // 手环唯一标识

    @TableField("user_id")
    private String userId;       // 绑定的用户ID

    @TableField("bracelet_name")
    private String braceletName; // 手环名称

    @TableField("battery")
    private Integer battery;     // 电量（%）

    @TableField("is_online")
    private Integer isOnline;    // 是否在线：1-是 0-否

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @TableField(value = "is_deleted", fill = FieldFill.INSERT)
    @TableLogic
    private Integer isDeleted;
}