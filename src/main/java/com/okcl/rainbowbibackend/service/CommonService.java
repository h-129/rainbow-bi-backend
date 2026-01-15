package com.okcl.rainbowbibackend.service;

import com.okcl.rainbowbibackend.model.vo.CaptchaVo;
import com.okcl.rainbowbibackend.model.vo.UploadResult;
import org.springframework.web.multipart.MultipartFile;

public interface CommonService {
    /**
     * 生成验证码
     *
     * @return
     */
    CaptchaVo generateCaptcha();

    /**
     * 文件上传
     *
     * @param file 文件
     * @return
     */
    UploadResult uploadImage(MultipartFile file);
}
