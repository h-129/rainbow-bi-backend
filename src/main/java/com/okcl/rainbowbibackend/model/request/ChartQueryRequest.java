package com.okcl.rainbowbibackend.model.request;

import com.okcl.rainbowbibackend.model.base.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class ChartQueryRequest extends PageQuery implements Serializable {

    @Serial
    private static final long serialVersionUID = -2249217894388383835L;
    /**
     * 分析目标
     */
    private String name;
    /**
     * 图表类型
     */
    private String chartType;
}
