package com.smarthome.server.aspect;

import com.alibaba.fastjson.JSON;
import com.smarthome.common.annotation.WeatherOperation;
import com.smarthome.pojo.dto.WeatherQueryDTO;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * 天气操作切面：统一记录天气查询的日志
 */
@Aspect
@Component
public class WeatherOperationAspect {
    private static final Logger log = LoggerFactory.getLogger(WeatherOperationAspect.class);

    // 切点：标记了@WeatherOperation的方法
    @Pointcut("@annotation(com.smarthome.common.annotation.WeatherOperation)")
    public void weatherOperationPointcut() {}

    @Around("weatherOperationPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        WeatherOperation annotation = method.getAnnotation(WeatherOperation.class);
        Object[] args = joinPoint.getArgs();

        // 提取天气查询请求参数
        WeatherQueryDTO dto = null;
        for (Object arg : args) {
            if (arg instanceof WeatherQueryDTO) {
                dto = (WeatherQueryDTO) arg;
                break;
            }
        }

        // 打印查询日志
        assert dto != null;
        log.info("开始执行{}：城市={}", annotation.operationType(), dto.getCity());
        long startTime = System.currentTimeMillis();

        try {
            // 执行天气查询核心逻辑
            Object result = joinPoint.proceed();

            // 打印成功日志
            long costTime = System.currentTimeMillis() - startTime;
            log.info("{}成功：城市={}，耗时={}ms，结果={}",
                    annotation.operationType(), dto.getCity(), costTime, JSON.toJSONString(result));
            return result;
        } catch (Exception e) {
            // 打印失败日志
            log.error("{}失败：城市={}，错误={}", annotation.operationType(), dto.getCity(), e.getMessage(), e);
            throw e;
        }
    }
}