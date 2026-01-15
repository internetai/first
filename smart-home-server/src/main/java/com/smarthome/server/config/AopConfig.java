package com.smarthome.server.config;

import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Configuration;

/**
 * AOP配置类：开启AspectJ动态代理，支持AOP切面功能
 */
@Configuration
@EnableAspectJAutoProxy(exposeProxy = true) // exposeProxy=true允许在切面中获取代理对象
public class AopConfig {
}