package com.okcl.rainbowbibackend.common;

import com.okcl.rainbowbibackend.enums.ErrorCode;

/**
 * 响应结果工具类
 */
public class ResultUtils {
    public static <T> Result<T> success() {
        return Result.build(null, ErrorCode.SUCCESS);
    }

    public static <T> Result<T> success(T data) {
        return Result.build(data, ErrorCode.SUCCESS);
    }

    public static <T> Result<T> error(ErrorCode errorCode) {
        return Result.build(null, errorCode);
    }

    public static <T> Result<T> error(ErrorCode errorCode, String message) {
        return Result.build(null, errorCode.getCode(), message);
    }
}
