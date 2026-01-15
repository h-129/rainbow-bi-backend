package com.okcl.rainbowbibackend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.model.entity.Chart;
import com.okcl.rainbowbibackend.model.request.ChartQueryRequest;
import com.okcl.rainbowbibackend.model.request.GenChartByAiRequest;
import com.okcl.rainbowbibackend.model.response.GenResult;
import com.okcl.rainbowbibackend.service.ChartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 图表控制器
 */
@RestController
@RequestMapping("/chart")
@Tag(name = "图表接口")
public class ChartController {
    @Resource
    private ChartService chartService;

    /**
     * 智能生成图表
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    @Operation(summary = "智能生成图表")
    @PostMapping("/gen")
    public Result<GenResult> genChartByAi(@RequestPart("file") MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest) {
        GenResult result = chartService.genChartByAi(multipartFile, genChartByAiRequest);
        return ResultUtils.success(result);
    }

    /**
     * 智能生成图表(异步)
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    @Operation(summary = "智能生成图表(异步)")
    @PostMapping("/genAsync")
    public Result<GenResult> genChartByAiAsync(@RequestPart("file") MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest) {
        GenResult result = chartService.genChartByAiAsync(multipartFile, genChartByAiRequest);
        return ResultUtils.success(result);
    }

    @GetMapping("/g")
    public Result<GenResult> gen() {
        Chart chart = chartService.getById(3);
        GenResult genResult = new GenResult();
        genResult.setChartId(chart.getId());
        genResult.setResult(chart.getGenResult());
        genResult.setOption(chart.getGenChart());
        return ResultUtils.success(genResult);
    }

    /**
     * 获取图表列表
     *
     * @param chartQueryRequest
     * @return
     */
    @Operation(summary = "获取图表列表")
    @PostMapping("/list")
    public Result<Page<Chart>> list(@RequestBody ChartQueryRequest chartQueryRequest) {
        Page<Chart> page = chartService.queryChartList(chartQueryRequest);
        return ResultUtils.success(page);
    }
}
