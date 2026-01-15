package com.okcl.rainbowbibackend.handler;

import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /**
     * 自定义异常
     *
     * @param e
     * @return
     */
    @ExceptionHandler(value = BusinessException.class)
    public Result<?> businessExceptionHandler(BusinessException e) {
        log.error("捕获到: businessException: {}", e.getMsg());
        return ResultUtils.error(e.getErrorCode(), e.getMsg());
    }

    /**
     * 运行时异常
     *
     * @param e
     * @return
     */
    @ExceptionHandler(value = RuntimeException.class)
    public Result<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("捕获到: runtimeException: ", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR);
    }
}
