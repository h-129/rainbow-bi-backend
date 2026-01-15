package com.okcl.rainbowbibackend.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum UserRoleEnum {
    USER(0, "user"),
    ADMIN(1, "admin");
    private final Integer code;
    private final String value;

    UserRoleEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }


    /**
     * 根据value获取枚举
     */
    public static UserRoleEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (UserRoleEnum userRoleEnum : UserRoleEnum.values()) {
            if (userRoleEnum.value.equals(value)) {
                return userRoleEnum;
            }
        }
        return null;
    }

    /**
     * 根据code获取枚举
     */
    public static UserRoleEnum getEnumByCode(Integer code) {
        if (ObjUtil.isEmpty(code)) {
            return null;
        }
        for (UserRoleEnum userRoleEnum : UserRoleEnum.values()) {
            if (userRoleEnum.code.equals(code)) {
                return userRoleEnum;
            }
        }
        return null;
    }
}
