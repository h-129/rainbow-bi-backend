package com.okcl.rainbowbibackend.model.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ChartAddRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -6748300678160990179L;
    /**
     * 分析目标
     */
    private String goal;

    /**
     * 图表数据
     */
    private String chartData;

    /**
     * 图表类型
     */
    private String chartType;
}
