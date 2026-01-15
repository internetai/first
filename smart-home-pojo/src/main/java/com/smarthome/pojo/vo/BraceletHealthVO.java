package com.smarthome.pojo.vo;

import lombok.Data;

import java.util.Date;

/**
 * 手环健康数据VO
 */
@Data
public class BraceletHealthVO {
    private String braceletId;   // 手环ID
    private Integer heartRate;   // 心率
    private Integer stepCount;   // 步数
    private Integer sleepTime;   // 睡眠时长（分钟）
    private Double bodyTemp;     // 体温
    private Date uploadTime;     // 上传时间
    private String healthTips;   // 健康提示
}