package com.okcl.rainbowbibackend.model.request;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class GenChartByAiRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -4489921955152480227L;
    /**
     * 图表名称
     */
    private String name;
    /**
     * 图表目标
     */
    private String goal;
    /**
     * 图表类型
     */
    private String chartType;

}
