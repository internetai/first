package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 设备操作日志注解：标记需要记录设备操作的方法
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DeviceOperationLog {
    /**
     * 操作类型（如"设备控制"、"新增设备"、"删除设备"）
     */
    String operationType() default "设备操作";
}