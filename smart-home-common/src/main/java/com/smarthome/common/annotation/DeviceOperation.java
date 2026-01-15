package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 设备操作注解（AOP切点标记）
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DeviceOperation {
    String operationType() default "";
    boolean checkPermission() default true;
    boolean recordLog() default true;
}