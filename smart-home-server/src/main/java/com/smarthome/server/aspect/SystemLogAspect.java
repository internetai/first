package com.smarthome.server.aspect;


import com.smarthome.common.exception.TokenException;
import com.smarthome.common.utils.JwtUtils;
import com.smarthome.common.utils.LogCommonUtils;
import com.smarthome.pojo.entity.SystemLog;
import com.smarthome.server.mapper.SystemLogMapper;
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
 * 系统日志切面
 * 基于AOP无侵入记录系统操作日志，继承通用基类消除重复逻辑
 */
@Aspect
@Component
public class SystemLogAspect extends BaseLogAspect<SystemLog> {

    // 初始化日志对象（基类已声明log字段）
    public SystemLogAspect() {
        this.log = LoggerFactory.getLogger(SystemLogAspect.class);
    }

    @Resource
    private SystemLogMapper systemLogMapper;

    @Resource
    private JwtUtils jwtUtils;

    /**
     * 切入点：匹配所有添加@SystemLog注解的方法
     */
    @Pointcut("@annotation(com.smarthome.common.annotation.SystemLog)")
    public void systemLogPointcut() {}

    /**
     * 环绕通知：执行前后统一记录系统日志
     */
    @Around("systemLogPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录操作开始时间（用于计算耗时）
        long startTime = System.currentTimeMillis();

        // 获取方法签名和注解信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        com.smarthome.common.annotation.SystemLog annotation =
                method.getAnnotation(com.smarthome.common.annotation.SystemLog.class);

        // 1. 调用通用工具类获取请求上下文（含非空校验）
        HttpServletRequest request = LogCommonUtils.getRequest(log);

        // 2. 构建系统日志实体 + 填充通用字段
        SystemLog systemLog = new SystemLog();
        LogCommonUtils.fillBaseLogInfo(systemLog, joinPoint, request, annotation.operationType());

        // 3. 解析用户ID（简化逻辑，避免函数式接口错误）
        String token = request.getHeader("token");
        if (token == null || token.isEmpty()) {
            log.error("【系统日志】请求头无token，用户未登录");
            throw new TokenException("token不能为空");
        }
        String currentUserId = jwtUtils.getUserIdFromToken(token);
        systemLog.setUserId(currentUserId);

        // 打印操作开始日志
        log.info("【系统日志】开始执行，用户ID：{}，操作类型：{}，接口地址：{}",
                currentUserId, annotation.operationType(), request.getRequestURI());

        try {
            // 执行原业务方法
            Object result = joinPoint.proceed();

            // 4. 调用基类通用方法保存成功日志
            saveLog(systemLog, currentUserId, 1, null, startTime);

            // 返回原方法执行结果
            return result;
        } catch (Exception e) {
            // 5. 调用基类通用方法保存失败日志
            saveLog(systemLog, currentUserId, 0, e.getMessage(), startTime);

            // 抛出异常，交给全局异常处理器处理
            throw e;
        }
    }

    /**
     * 实现基类抽象方法：保存系统日志到数据库
     */
    @Override
    protected void doSaveLog(SystemLog logEntity) {
        systemLogMapper.insert(logEntity);
    }

    /**
     * 实现基类抽象方法：指定日志类型
     */
    @Override
    protected String getLogType() {
        return "系统日志";
    }
}