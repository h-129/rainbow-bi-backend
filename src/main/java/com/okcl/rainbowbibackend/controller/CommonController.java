package com.okcl.rainbowbibackend.controller;

import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.model.vo.CaptchaVo;
import com.okcl.rainbowbibackend.model.vo.UploadResult;
import com.okcl.rainbowbibackend.service.CommonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 通用控制器
 */
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common")
public class CommonController {
    @Resource
    private CommonService commonService;

    /**
     * 生成验证码
     *
     * @return
     */
    @Operation(summary = "生成验证码")
    @GetMapping("/captcha")
    public Result<CaptchaVo> generateCaptcha() {
        return ResultUtils.success(commonService.generateCaptcha());
    }

    /**
     * 文件上传
     *
     * @param file
     * @return
     */
    @Operation(summary = "图片上传")
    @PostMapping("/upload/image")
    public Result<UploadResult> upload(@RequestPart("file") MultipartFile file) {
        UploadResult uploadResult = commonService.uploadImage(file);
        return ResultUtils.success(uploadResult);
    }
}
