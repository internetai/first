package com.smarthome.common.enums;

import lombok.Getter;

/**
 * 角色枚举
 */
@Getter
public enum RoleEnum {
    ADMIN("ADMIN", "超级管理员"),
    FAMILY_ADMIN("FAMILY_ADMIN", "家庭管理员"),
    FAMILY_MEMBER("FAMILY_MEMBER", "普通成员"),
    GUEST("GUEST", "访客");

    private final String code;
    private final String desc;

    RoleEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static RoleEnum getByCode(String code) {
        for (RoleEnum e : values()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        return null;
    }
}