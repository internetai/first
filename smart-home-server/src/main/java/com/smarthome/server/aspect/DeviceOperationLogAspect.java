package com.smarthome.server.aspect;


import com.smarthome.common.utils.JwtUtils;
import com.smarthome.common.utils.LogCommonUtils;
import com.smarthome.pojo.entity.DeviceOperationLog;
import com.smarthome.server.mapper.DeviceOperationLogMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
public class DeviceOperationLogAspect extends BaseLogAspect<DeviceOperationLog> {
    // 初始化日志对象
    public DeviceOperationLogAspect() {
        this.log = LoggerFactory.getLogger(DeviceOperationLogAspect.class);
    }

    @Resource
    private DeviceOperationLogMapper deviceOperationLogMapper;
    @Resource
    private JwtUtils jwtUtils;

    @Pointcut("@annotation(com.smarthome.common.annotation.DeviceOperationLog)")
    public void deviceOperationPointcut() {}

    @Around("deviceOperationPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        com.smarthome.common.annotation.DeviceOperationLog annotation =
                method.getAnnotation(com.smarthome.common.annotation.DeviceOperationLog.class);

        // 1. 获取请求
        HttpServletRequest request = LogCommonUtils.getRequest(log);

        // 2. 构建日志实体
        DeviceOperationLog operationLog = new DeviceOperationLog();
        LogCommonUtils.fillBaseLogInfo(operationLog, joinPoint, request, annotation.operationType());

        // 3. 解析用户ID
        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.error("【设备操作日志】请求头无token");
            throw new com.smarthome.common.exception.TokenException("token不能为空");
        }
        String currentUserId = jwtUtils.getUserIdFromToken(token);
        operationLog.setUserId(currentUserId);

        log.info("【设备操作日志】开始执行，用户ID：{}，操作：{}，接口：{}",
                currentUserId, annotation.operationType(), request.getRequestURI());

        try {
            Object result = joinPoint.proceed();
            // 调用基类通用保存方法
            saveLog(operationLog, currentUserId, 1, null, startTime);
            return result;
        } catch (Exception e) {
            saveLog(operationLog, currentUserId, 0, e.getMessage(), startTime);
            throw e;
        }
    }

    // 实现基类抽象方法：保存日志
    @Override
    protected void doSaveLog(DeviceOperationLog logEntity) {
        deviceOperationLogMapper.insert(logEntity);
    }

    // 实现基类抽象方法：日志类型
    @Override
    protected String getLogType() {
        return "设备操作日志";
    }
}