package com.smarthome.pojo.dto;

import lombok.Data;

/**
 * 手环数据上传DTO
 */
@Data
public class BraceletDataDTO {
    private String braceletId;   // 手环ID
    private String heartRate;    // 心率
    private String stepCount;    // 步数
    private String sleepTime;    // 睡眠时长（分钟）
    private String bodyTemp;     // 体温
    private String uploadTime;   // 上传时间
}