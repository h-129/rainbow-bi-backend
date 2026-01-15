package com.okcl.rainbowbibackend.model.base;

import lombok.Data;

/**
 * 分页查询基础
 */
@Data
public class PageQuery {
    private Integer pageNum;//页码
    private Integer pageSize;//每页数量
}
