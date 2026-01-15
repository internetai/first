package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.util.Date;

/**
 * 手环健康数据实体（记录心率、步数等信息）
 */
@Data
@TableName("t_bracelet_health_data")
public class BraceletHealthData {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("bracelet_id")
    private String braceletId;   // 关联手环的bracelet_id

    @TableField("heart_rate")
    private Integer heartRate;   // 心率（次/分钟）

    @TableField("step_count")
    private Integer stepCount;   // 步数

    @TableField("sleep_time")
    private Integer sleepTime;   // 睡眠时长（分钟）

    @TableField("body_temp")
    private Double bodyTemp;     // 体温（℃）

    @TableField("upload_time")
    private Date uploadTime;     // 数据上传时间

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;
}