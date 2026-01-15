package com.smarthome.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 登录日志实体：继承BaseLog通用字段，补充登录特有字段
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("t_login_log")
public class LoginLog extends BaseLog {
    /** 登录设备（如"PC端/移动端/小程序"） */
    @TableField("login_device")
    private String loginDevice;

    /** 登录状态：1-成功 0-失败 */
    @TableField("login_status")
    private Integer loginStatus;

    /** 失败原因（登录失败时填充，如"密码错误/账号不存在"） */
    @TableField("fail_reason")
    private String failReason;

    /**
     * 登录手机号（补充缺失字段）
     */
    @TableField("phone")
    private String phone;

    /**
     * 登录时间（补充缺失字段）
     */
    @TableField("login_time")
    private Date loginTime;

    /**
     * 登录方式（可选扩展：如"密码登录"/"验证码登录"/"第三方登录"）
     */
    @TableField("login_type")
    private String loginType;

}