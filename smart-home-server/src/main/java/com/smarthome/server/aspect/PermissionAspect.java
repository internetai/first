package com.smarthome.server.aspect;

import com.smarthome.common.utils.JwtUtils;
import com.smarthome.common.utils.LogCommonUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * 权限校验切面
 */
@Aspect
@Component
public class PermissionAspect {
    private static final Logger log = LoggerFactory.getLogger(PermissionAspect.class);

    @Resource
    private JwtUtils jwtUtils;

    // 修复1：替换为实际存在的切入点（示例：匹配所有Controller方法）
    @Pointcut("execution(* com.smarthome.server.controller.*.*(..))")
    public void permissionPointcut() {}

    @Around("permissionPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        // 1. 获取请求上下文
        HttpServletRequest request = LogCommonUtils.getRequest(log);

        // 2. 解析用户ID
        String token = request.getHeader("token");
        String currentUserId = jwtUtils.getUserIdFromToken(token);

        // 3. 权限校验逻辑（修复2：实际使用userId参数）
        if (!checkPermission(currentUserId)) {
            log.error("【权限校验】用户ID：{} 无操作权限", currentUserId);
            throw new RuntimeException("无操作权限");
        }

        log.info("【权限校验】用户ID：{} 权限校验通过", currentUserId);
        return joinPoint.proceed();
    }

    /**
     * 权限校验逻辑（实际使用userId）
     */
    private boolean checkPermission(String userId) {
        // 示例：根据userId查询用户权限（如从数据库获取）
        log.debug("【权限校验】正在校验用户ID：{} 的权限", userId);
        return true; // 实际业务中替换为真实校验结果
    }
}