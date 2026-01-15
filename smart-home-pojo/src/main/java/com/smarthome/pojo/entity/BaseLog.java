package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.util.Date;

/**
 * 所有日志实体的基类：统一通用字段
 */
@Data
public class BaseLog {
    /** 主键ID（所有日志表通用） */
    @TableId(type = com.baomidou.mybatisplus.annotation.IdType.AUTO)
    private Long id;

    /** 用户ID */
    @TableField("user_id")
    private String userId;

    /** 用户名 */
    @TableField("username")
    private String username;

    /** 操作类型（如"设备控制"、"用户登录"） */
    @TableField("operation_type")
    private String operationType;

    /** 操作内容（请求参数/备注） */
    @TableField("operation_content")
    private String operationContent;

    /** 操作IP */
    @TableField("ip")
    private String ip;

    /** 操作时间 */
    @TableField("operation_time")
    private Date operationTime;

    /** 操作状态：1-成功 0-失败 */
    @TableField("status")
    private Integer status;

    /** 错误信息（失败时填充） */
    @TableField("error_msg")
    private String errorMsg;

    /** 逻辑删除：0-未删 1-已删 */
    @TableField("is_deleted")
    @TableLogic
    private Integer isDeleted;
}