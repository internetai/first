package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 设备操作日志实体：继承BaseLog，补充特有字段
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_device_operation_log")
public class DeviceOperationLog extends BaseLog {
    /** 设备ID（设备操作日志特有字段） */
    @TableField("device_id")
    private String deviceId;

    @TableField("operator")
    private String operator; // 新增字段，对应数据库operator列
}