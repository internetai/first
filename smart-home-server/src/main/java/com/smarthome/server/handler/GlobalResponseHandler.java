package com.smarthome.server.handler; // 修复拼写错误：'smarthome'

import org.springframework.lang.NonNull; // 引入非空注解
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 全局响应处理器
 */
@RestControllerAdvice
public class GlobalResponseHandler {

    // 修复：添加@NonNull注解，匹配@NonNullApi要求
    @ExceptionHandler(Exception.class)
    public Object handleException(
            @NonNull Exception e,
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response
    ) {
        // 异常处理逻辑
        return "处理异常：" + e.getMessage();
    }

    // 其他方法同理，给参数添加@NonNull
    @ExceptionHandler(IllegalArgumentException.class)
    public Object handleIllegalArgument(
            @NonNull IllegalArgumentException e,
            @NonNull HttpServletRequest request
    ) {
        return "参数错误：" + e.getMessage();
    }
}