package com.okcl.rainbowbibackend.common;

import com.okcl.rainbowbibackend.enums.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 通一返回结果
 *
 * @param <T>
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> implements Serializable {
    private int code;
    private String msg;
    private T data;

    // 返回数据
    public static <T> Result<T> build(T data, Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setData(data);
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }

    // 通过枚举构造Result对象
    public static <T> Result<T> build(T data, ErrorCode errorCode) {
        return build(data, errorCode.getCode(), errorCode.getMsg());
    }
}
