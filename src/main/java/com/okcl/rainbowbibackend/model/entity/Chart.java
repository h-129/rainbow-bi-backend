package com.okcl.rainbowbibackend.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.Map;

/**
 * 图表信息表
 *
 * @TableName chart
 */
@TableName(value = "chart", autoResultMap = true)
@Data
public class Chart {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 图表名称
     */
    private String name;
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

    /**
     * 生成的图表数据
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private Map<String, Object> genChart;

    /**
     * 生成的分析结论
     */
    private String genResult;
    /**
     * 运行状态
     */
    private Integer status;
    /**
     * 执行信息
     */
    private String execMessage;
    /**
     * 绑定的用户id
     */
    private Long userId;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 是否删除（0-未删，1-已删）
     */
    @TableLogic
    private Integer isDelete;
}