package com.okcl.rainbowbibackend.model.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ChartEditRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = -88044549406784902L;
    /**
     * 图表ID
     */
    private Long id;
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
