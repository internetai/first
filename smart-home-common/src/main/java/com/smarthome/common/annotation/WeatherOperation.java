package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 天气操作注解（AOP切点标记）
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface WeatherOperation {
    String operationType() default "天气查询";
    boolean recordLog() default true;
}