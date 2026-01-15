package com.smarthome.common.annotation;

import java.lang.annotation.*;

/**
 * 权限校验注解（AOP切点标记）
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequirePermission {
    String[] value() default {}; // 所需权限编码
}