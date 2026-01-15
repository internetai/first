package com.smarthome.common.utils;

import com.alibaba.fastjson.JSON;
import com.smarthome.common.exception.TokenException;
import com.smarthome.pojo.entity.BaseLog;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.slf4j.Logger;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;

public class LogCommonUtils {
    // 1. 获取请求（简化）
    public static HttpServletRequest getRequest(Logger log) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            log.error("请求上下文为空");
            throw new RuntimeException("请求上下文不存在");
        }
        return attributes.getRequest();
    }

    // 2. 构建日志实体（直接针对BaseLog，不使用泛型）
    public static void fillBaseLogInfo(BaseLog logEntity, ProceedingJoinPoint joinPoint, HttpServletRequest request, String operationType) {
        logEntity.setOperationType(operationType);
        logEntity.setIp(request.getRemoteAddr());
        logEntity.setOperationTime(new Date());
        logEntity.setOperationContent(JSON.toJSONString(joinPoint.getArgs()));
    }

    // 3. 解析用户ID
    public static String getUserIdFromToken(HttpServletRequest request, JwtUtils jwtUtils, Logger log) {
        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.error("token为空");
            throw new TokenException("token不能为空");
        }
        return jwtUtils.getUserIdFromToken(token);
    }
}