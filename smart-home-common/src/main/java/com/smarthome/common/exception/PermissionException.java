package com.smarthome.common.exception;

import lombok.Data;

/**
 * 权限异常
 */
@Data
public class PermissionException extends RuntimeException {
    private Integer code;
    private String message;

    public PermissionException(String message) {
        super(message);
        this.code = 403;
        this.message = message;
    }
}