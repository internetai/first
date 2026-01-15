package com.smarthome.common.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 业务异常：用于捕获业务逻辑中的错误（如参数错误、数据不存在等）
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BusinessException extends RuntimeException {
    private Integer code; // 异常编码（默认400）

    public BusinessException(String message) {
        super(message);
        this.code = 400;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}