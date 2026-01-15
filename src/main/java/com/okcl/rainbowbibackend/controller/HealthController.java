package com.okcl.rainbowbibackend.controller;

import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.properties.JwtProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
@Slf4j
@Tag(name = "健康接口")
public class HealthController {
    @Resource
    private JwtProperties jwtProperties;

    /**
     * 检查程序运行状态
     *
     * @return
     */

    @Operation(summary = "检查程序运行状态")
    @GetMapping("/check")
    public Result<String> check() {
        log.info("程序运行健康....");
        return ResultUtils.success(jwtProperties.getHeader());
    }
}
