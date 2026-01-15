package com.okcl.rainbowbibackend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.okcl.rainbowbibackend.model.entity.Chart;
import com.okcl.rainbowbibackend.model.request.ChartQueryRequest;
import com.okcl.rainbowbibackend.model.request.GenChartByAiRequest;
import com.okcl.rainbowbibackend.model.response.GenResult;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author 20846
 * @description 针对表【chart(图表信息表)】的数据库操作Service
 * @createDate 2025-12-23 10:17:51
 */
public interface ChartService extends IService<Chart> {
    /**
     * 智能生成图表
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    GenResult genChartByAi(MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest);

    /**
     * 查询图表列表
     *
     * @param chartQueryRequest
     * @return
     */
    Page<Chart> queryChartList(ChartQueryRequest chartQueryRequest);

    /**
     * 智能生成图表(异步)
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    GenResult genChartByAiAsync(MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest);
}
