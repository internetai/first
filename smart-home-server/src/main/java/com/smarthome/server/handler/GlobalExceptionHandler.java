package com.smarthome.server.handler;

import com.smarthome.common.exception.BusinessException;
import com.smarthome.common.exception.PermissionException;
import com.smarthome.common.exception.TokenException;
import com.smarthome.common.result.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：统一捕获并处理系统中所有异常，返回标准化响应
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 业务异常处理
    @ExceptionHandler(BusinessException.class)
    public Result<String> handleBusinessException(BusinessException e) {
        log.error("业务异常：{}", e.getMessage(), e);
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 权限异常处理
    @ExceptionHandler(PermissionException.class)
    public Result<String> handlePermissionException(PermissionException e) {
        log.error("权限异常：{}", e.getMessage(), e);
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 令牌异常处理
    @ExceptionHandler(TokenException.class)
    public Result<String> handleTokenException(TokenException e) {
        log.error("令牌异常：{}", e.getMessage(), e);
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 通用异常处理
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e) {
        log.error("系统异常：{}", e.getMessage(), e);
        return Result.fail(500, "系统异常，请联系管理员");
    }
}