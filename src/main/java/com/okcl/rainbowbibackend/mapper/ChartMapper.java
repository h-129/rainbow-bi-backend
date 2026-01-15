package com.okcl.rainbowbibackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.okcl.rainbowbibackend.model.entity.Chart;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author 20846
 * @description 针对表【chart(图表信息表)】的数据库操作Mapper
 * @createDate 2025-12-23 10:17:51
 * @Entity generator.domain.Chart
 */
@Mapper
public interface ChartMapper extends BaseMapper<Chart> {

}




