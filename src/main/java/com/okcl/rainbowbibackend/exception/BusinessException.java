package com.okcl.rainbowbibackend.exception;

import com.okcl.rainbowbibackend.enums.ErrorCode;
import lombok.Getter;

/**
 * 自定义业务异常
 */
@Getter
public class BusinessException extends RuntimeException {
    /**
     * 异常码
     */
    private final int code;
    /**
     * 异常信息
     */
    private final String msg;
    /**
     * 错误枚举类
     */
    private ErrorCode errorCode;

    /**
     * 自定义异常及其信息
     *
     * @param code
     * @param msg
     */
    public BusinessException(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * 使用自带的异常
     *
     * @param errorCode
     */
    public BusinessException(ErrorCode errorCode) {
        this.errorCode = errorCode;
        this.code = errorCode.getCode();
        this.msg = errorCode.getMsg();
    }

    /**
     * 使用自带的异常，并自定义信息
     *
     * @param errorCode
     * @param msg
     */
    public BusinessException(ErrorCode errorCode, String msg) {
        this.errorCode = errorCode;
        this.code = errorCode.getCode();
        this.msg = msg;
    }
}
