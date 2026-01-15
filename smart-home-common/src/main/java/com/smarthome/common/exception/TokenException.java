package com.smarthome.common.exception;

import lombok.Data;

/**
 * 令牌异常
 */
@Data
public class TokenException extends RuntimeException {
    private Integer code;
    private String message;

    public TokenException(String message) {
        super(message);
        this.code = 401;
        this.message = message;
    }
}