package com.okcl.rainbowbibackend.controller;

import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.threads.ThreadPoolExecutor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

/**
 * 线程池测试
 */
@RestController
@Tag(name = "线程池测试")
@RequestMapping("/queue")
@Slf4j
public class QueueController {
    @Resource
    private ThreadPoolExecutor threadPoolExecutor;

    @Operation(summary = "添加任务")
    @GetMapping("/addTask")
    public void addTask(String name) {
        //添加任务
        CompletableFuture.runAsync(() -> {
            log.info("任务启动：{}", name);
            try {
                Thread.sleep(60000);
            } catch (InterruptedException e) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, "任务异常");
            }
        }, threadPoolExecutor);
    }

    /**
     * 查询线程池信息
     */
    @Operation(summary = "查询线程池信息")
    @GetMapping("/queryThreadPoolInfo")
    public Result<String> queryThreadPoolInfo() {
        int corePoolSize = threadPoolExecutor.getCorePoolSize();
        int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
        int activeCount = threadPoolExecutor.getActiveCount();
        long completedTaskCount = threadPoolExecutor.getCompletedTaskCount();
        long taskCount = threadPoolExecutor.getTaskCount();
        int size = threadPoolExecutor.getQueue().size();
        String threadPoolInfo = "核心线程数：" + corePoolSize +
                "最大线程数：" + maximumPoolSize +
                "活动线程数：" + activeCount +
                "已完成任务数：" + completedTaskCount +
                "任务数：" + taskCount +
                "队列大小：" + size;
        return ResultUtils.success(threadPoolInfo);
    }
}
