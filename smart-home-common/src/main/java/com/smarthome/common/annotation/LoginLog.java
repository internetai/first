package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 登录日志注解：标记需要记录登录日志的方法
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LoginLog {
    /** 登录操作类型（如"用户登录/退出登录"） */
    String operationType() default "用户登录";
}