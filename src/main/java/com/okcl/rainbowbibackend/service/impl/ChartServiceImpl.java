package com.okcl.rainbowbibackend.service.impl;

import cn.hutool.core.io.FileUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.okcl.rainbowbibackend.ai.app.GenApp;
import com.okcl.rainbowbibackend.enums.ChartStatusEnum;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import com.okcl.rainbowbibackend.manager.RedisLimiterManager;
import com.okcl.rainbowbibackend.mapper.ChartMapper;
import com.okcl.rainbowbibackend.model.entity.Chart;
import com.okcl.rainbowbibackend.model.request.ChartQueryRequest;
import com.okcl.rainbowbibackend.model.request.GenChartByAiRequest;
import com.okcl.rainbowbibackend.model.response.GenResult;
import com.okcl.rainbowbibackend.service.ChartService;
import com.okcl.rainbowbibackend.utils.ExcelUtils;
import com.okcl.rainbowbibackend.utils.ThrowUtils;
import com.okcl.rainbowbibackend.utils.UserHolder;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.apache.tomcat.util.threads.ThreadPoolExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * @author 20846
 * @description 针对表【chart(图表信息表)】的数据库操作Service实现
 * @createDate 2025-12-23 10:17:51
 */
@Service
public class ChartServiceImpl extends ServiceImpl<ChartMapper, Chart> implements ChartService {
    @Resource
    private GenApp genApp;
    @Resource
    private RedisLimiterManager redisLimiterManager;
    @Resource
    private ThreadPoolExecutor threadPoolExecutor;

    /**
     * 智能生成图表
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    @Override
    @Transactional
    public GenResult genChartByAi(MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest) {
        //获取当前登录用户
        Long userId = UserHolder.getUser();
        ThrowUtils.throwIf(userId == null, ErrorCode.NOT_LOGIN_ERROR, "请先登录");
        String name = genChartByAiRequest.getName();
        String goal = genChartByAiRequest.getGoal();
        String chartType = genChartByAiRequest.getChartType();
        ThrowUtils.throwIf(StringUtils.isNotBlank(name) && name.length() > 100, ErrorCode.PARAMS_ERROR, "名称过长");
        ThrowUtils.throwIf(StringUtils.isEmpty(goal), ErrorCode.PARAMS_ERROR, "目标不能为空");
        //验证文件格式大小
        validateExcelFile(multipartFile);
        //为每一个用户生成一个限流器
        redisLimiterManager.doRateLimit("genChartByAi_" + userId);
        String res = ExcelUtils.excelToCsv(multipartFile);
        StringBuilder sb = new StringBuilder();
        //用户输入
        sb.append("分析目标:").append(goal).append("\n");
        if (StringUtils.isNotBlank(chartType)) {
            sb.append("图表类型:").append(chartType).append("\n");
        }
        sb.append("数据:").append(res);
        String uuid = UUID.randomUUID().toString();
        GenResult genResult = null;
        try {
            genResult = genApp.genResult(sb.toString(), uuid);
        } catch (Exception e) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "AI生成错误");
        }
        //存入数据库
        Chart chart = new Chart();
        chart.setName(name);
        chart.setGoal(goal);
        chart.setChartData(res);
        chart.setChartType(chartType);
        chart.setGenChart(genResult.getOption());
        chart.setGenResult(genResult.getResult());
        chart.setUserId(userId);
        chart.setCreateTime(new Date());
        boolean save = this.save(chart);
        ThrowUtils.throwIf(!save, ErrorCode.OPERATION_ERROR, "保存图表失败");
        genResult.setChartId(chart.getId());
        return genResult;
    }

    /**
     * 查询图表列表
     *
     * @param chartQueryRequest
     * @return
     */
    @Override
    public Page<Chart> queryChartList(ChartQueryRequest chartQueryRequest) {
        //获取当前登录用户
        Long userId = UserHolder.getUser();
        ThrowUtils.throwIf(userId == null, ErrorCode.NOT_LOGIN_ERROR, "请先登录");
        ThrowUtils.throwIf(chartQueryRequest == null, ErrorCode.PARAMS_ERROR);
        Page<Chart> page = new Page<>(chartQueryRequest.getPageNum(), chartQueryRequest.getPageSize());
        String name = chartQueryRequest.getName();
        String chartType = chartQueryRequest.getChartType();
        LambdaQueryWrapper<Chart> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(name)) {
            queryWrapper.like(Chart::getName, name);
        }
        if (StringUtils.isNotBlank(chartType)) {
            queryWrapper.eq(Chart::getChartType, chartType);
        }
        queryWrapper.eq(Chart::getUserId, userId);
        return this.page(page, queryWrapper);
    }

    /**
     * 智能生成图表(异步)
     *
     * @param multipartFile
     * @param genChartByAiRequest
     * @return
     */
    @Override
    public GenResult genChartByAiAsync(MultipartFile multipartFile, GenChartByAiRequest genChartByAiRequest) {
        //获取当前登录用户
        Long userId = UserHolder.getUser();
        ThrowUtils.throwIf(userId == null, ErrorCode.NOT_LOGIN_ERROR, "请先登录");
        String name = genChartByAiRequest.getName();
        String goal = genChartByAiRequest.getGoal();
        String chartType = genChartByAiRequest.getChartType();
        ThrowUtils.throwIf(StringUtils.isNotBlank(name) && name.length() > 100, ErrorCode.PARAMS_ERROR, "名称过长");
        ThrowUtils.throwIf(StringUtils.isEmpty(goal), ErrorCode.PARAMS_ERROR, "目标不能为空");
        //验证文件格式大小
        validateExcelFile(multipartFile);
        //为每一个用户生成一个限流器
        redisLimiterManager.doRateLimit("genChartByAi_" + userId);
        String res = ExcelUtils.excelToCsv(multipartFile);
        StringBuilder sb = new StringBuilder();
        //用户输入
        sb.append("分析目标:").append(goal).append("\n");
        if (StringUtils.isNotBlank(chartType)) {
            sb.append("图表类型:").append(chartType).append("\n");
        }
        sb.append("数据:").append(res);
        //存入数据库
        Chart chart = new Chart();
        chart.setName(name);
        chart.setGoal(goal);
        chart.setChartData(res);
        chart.setChartType(chartType);
        chart.setUserId(userId);
        chart.setStatus(ChartStatusEnum.WAITING.getCode());
        chart.setCreateTime(new Date());
        boolean save = this.save(chart);
        ThrowUtils.throwIf(!save, ErrorCode.OPERATION_ERROR, "保存图表失败");
        //提交任务异步执行
        CompletableFuture.runAsync(() -> {
            //修改状态
            Chart chartDb = new Chart();
            chartDb.setId(chart.getId());
            chartDb.setStatus(ChartStatusEnum.RUNNING.getCode());
            boolean update = this.updateById(chartDb);
            if (!update) {
                handleChartUpdateError(chart.getId(), "更新图表状态失败");
                return;
            }
            String uuid = UUID.randomUUID().toString();
            GenResult genResultByAi = null;
            try {
                genResultByAi = genApp.genResult(sb.toString(), uuid);
            } catch (Exception e) {
                handleChartUpdateError(chart.getId(), "AI生成错误");
                return;
            }
            Chart updateChartResult = new Chart();
            updateChartResult.setId(chart.getId());
            updateChartResult.setStatus(ChartStatusEnum.SUCCEED.getCode());
            if (genResultByAi != null) {
                updateChartResult.setGenChart(genResultByAi.getOption());
            }
            if (genResultByAi != null) {
                updateChartResult.setGenResult(genResultByAi.getResult());
            }
            boolean updateResult = this.updateById(updateChartResult);
            if (!updateResult) {
                handleChartUpdateError(chart.getId(), "更新图表状态失败");
            }
        }, threadPoolExecutor);
        GenResult genResult = new GenResult();
        genResult.setChartId(chart.getId());
        return genResult;
    }

    private void handleChartUpdateError(long chartId, String execMessage) {
        Chart updateChart = new Chart();
        updateChart.setId(chartId);
        updateChart.setStatus(ChartStatusEnum.FAILED.getCode());
        updateChart.setExecMessage(execMessage);
        boolean updateResult = this.updateById(updateChart);
        if (!updateResult) {
            log.error("更新图表状态失败" + chartId + "," + execMessage);
        }
    }

    private void validateExcelFile(MultipartFile file) {
        ThrowUtils.throwIf(file == null, ErrorCode.PARAMS_ERROR, "文件不能为空");
        ThrowUtils.throwIf(file.getSize() > 1024 * 1024 * 10, ErrorCode.PARAMS_ERROR, "文件大小不能超过10M");
        //允许的文件格式
        final List<String> ALLOW_FORMAT_LIST = java.util.List.of("xlsx", "xls");
        String suffix = FileUtil.getSuffix(file.getOriginalFilename());//文件名后缀
        ThrowUtils.throwIf(!ALLOW_FORMAT_LIST.contains(suffix), ErrorCode.PARAMS_ERROR, "文件格式错误");
    }
}




