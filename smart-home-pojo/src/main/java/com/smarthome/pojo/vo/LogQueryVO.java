package com.smarthome.pojo.vo;

import lombok.Data;

import java.util.Date;

/**
 * 日志查询VO
 */
@Data
public class LogQueryVO {
    private Long id;             // 日志ID
    private String userId;       // 用户ID
    private String username;     // 用户名
    private String operationType; // 操作类型
    private String operationContent; // 操作内容
    private String ip;           // IP地址
    private Date operationTime;  // 操作时间
    private Integer status;      // 状态
    private String errorMsg;     // 错误信息
}