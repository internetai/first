package com.smarthome.server.aspect;


import com.smarthome.common.utils.JwtUtils;
import com.smarthome.common.utils.LogCommonUtils;
import com.smarthome.pojo.entity.LoginLog;
import com.smarthome.server.mapper.LoginLogMapper;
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

/**
 * 登录日志切面：基于AOP记录用户登录行为，继承通用基类消除重复逻辑
 */
@Aspect
@Component
public class LoginLogAspect extends BaseLogAspect<LoginLog> {

    // 初始化日志对象（基类已声明log字段）
    public LoginLogAspect() {
        this.log = LoggerFactory.getLogger(LoginLogAspect.class);
    }

    @Resource
    private LoginLogMapper loginLogMapper;

    @Resource
    private JwtUtils jwtUtils;

    /**
     * 切入点：匹配所有添加@LoginLog注解的方法（如登录接口）
     */
    @Pointcut("@annotation(com.smarthome.common.annotation.LoginLog)")
    public void loginLogPointcut() {}

    /**
     * 环绕通知：记录登录行为全流程日志
     */
    @Around("loginLogPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        com.smarthome.common.annotation.LoginLog annotation =
                method.getAnnotation(com.smarthome.common.annotation.LoginLog.class);

        // 1. 获取请求上下文（通用工具类）
        HttpServletRequest request = LogCommonUtils.getRequest(log);

        // 2. 构建登录日志实体 + 填充通用字段
        LoginLog loginLog = new LoginLog();
        LogCommonUtils.fillBaseLogInfo(loginLog, joinPoint, request, annotation.operationType());

        // 3. 解析用户ID（登录场景：优先从请求参数/Token解析，此处示例从Token解析）
        String token = request.getHeader("token");
        String currentUserId = null;
        if (token != null && !token.isEmpty()) {
            currentUserId = jwtUtils.getUserIdFromToken(token);
            loginLog.setUserId(currentUserId);
        }

        // 补充登录特有字段：登录设备（示例从请求头获取）
        String userAgent = request.getHeader("User-Agent");
        loginLog.setLoginDevice(parseDevice(userAgent)); // 解析设备类型

        log.info("【登录日志】开始执行，用户ID：{}，操作类型：{}，登录设备：{}",
                currentUserId, annotation.operationType(), loginLog.getLoginDevice());

        try {
            // 执行登录核心逻辑
            Object result = joinPoint.proceed();

            // 4. 保存成功登录日志
            loginLog.setLoginStatus(1); // 1-登录成功
            saveLog(loginLog, currentUserId, 1, null, startTime);

            return result;
        } catch (Exception e) {
            // 5. 保存失败登录日志
            loginLog.setLoginStatus(0); // 0-登录失败
            loginLog.setFailReason(e.getMessage()); // 记录失败原因
            saveLog(loginLog, currentUserId, 0, e.getMessage(), startTime);

            throw e;
        }
    }

    /**
     * 实现基类抽象方法：保存登录日志到数据库
     */
    @Override
    protected void doSaveLog(LoginLog logEntity) {
        loginLogMapper.insert(logEntity);
    }

    /**
     * 实现基类抽象方法：指定日志类型
     */
    @Override
    protected String getLogType() {
        return "登录日志";
    }

    /**
     * 辅助方法：解析User-Agent获取登录设备类型
     */
    private String parseDevice(String userAgent) {
        if (userAgent == null) {
            return "未知设备";
        }
        if (userAgent.contains("Mobile") || userAgent.contains("Android") || userAgent.contains("iOS")) {
            return "移动端";
        } else if (userAgent.contains("Windows") || userAgent.contains("Macintosh")) {
            return "PC端";
        } else if (userAgent.contains("WeChat")) {
            return "微信小程序";
        } else {
            return "未知设备";
        }
    }
}