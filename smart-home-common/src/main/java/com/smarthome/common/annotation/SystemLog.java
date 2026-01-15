package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 系统日志注解：标记需要记录系统日志的方法
 */
@Target({ElementType.METHOD}) // 仅作用于方法
@Retention(RetentionPolicy.RUNTIME) // 运行时保留，允许反射获取
@Documented
public @interface SystemLog {
    /**
     * 操作类型（如"设备控制"、"用户新增"）
     */
    String operationType() default "系统操作";
}