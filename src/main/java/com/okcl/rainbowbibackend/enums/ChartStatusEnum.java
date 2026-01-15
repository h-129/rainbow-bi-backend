package com.okcl.rainbowbibackend.enums;

import lombok.Getter;

/**
 * 图表状态枚举类
 */
@Getter
public enum ChartStatusEnum {
    WAITING(0, "等待中"),
    RUNNING(1, "运行中"),
    SUCCEED(2, "成功"),
    FAILED(3, "失败");
    private final Integer code;
    private final String value;

    ChartStatusEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }
}
