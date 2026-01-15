package com.okcl.rainbowbibackend.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.generator.RandomGenerator;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import com.okcl.rainbowbibackend.constant.RedisConstant;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.model.vo.CaptchaVo;
import com.okcl.rainbowbibackend.model.vo.UploadResult;
import com.okcl.rainbowbibackend.service.CommonService;
import com.okcl.rainbowbibackend.utils.ThrowUtils;
import jakarta.annotation.Resource;
import org.dromara.x.file.storage.core.FileStorageService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class CommonServiceImpl implements CommonService {
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private FileStorageService fileStorageService;

    /**
     * 生成验证码
     *
     * @return
     */
    @Override
    public CaptchaVo generateCaptcha() {
        //生成验证码
        //定义图形验证码的长和宽
        RandomGenerator randomGenerator = new RandomGenerator("0123456789", 4);
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(200, 100);
        lineCaptcha.setGenerator(randomGenerator);
        String code = lineCaptcha.getCode();//验证码结果
        String uuid = IdUtil.simpleUUID();//唯一标识符
        String key = RedisConstant.LOGIN_CODE_KEY + uuid;
        Long expire = RedisConstant.LOGIN_CODE_TTL;//过期时间
        //将验证码保存到redis中 5分钟过期
        stringRedisTemplate.opsForValue().set(key, code, expire, TimeUnit.MINUTES);
        CaptchaVo captchaVo = new CaptchaVo();
        captchaVo.setImg(lineCaptcha.getImageBase64Data());
        captchaVo.setUuid(uuid);
        return captchaVo;
    }

    /**
     * 文件上传
     *
     * @param file 文件
     * @return 上传结果
     */
    @Override
    public UploadResult uploadImage(MultipartFile file) {
        //校验文件要是图片
        validateImageFile(file);
        String format = new SimpleDateFormat("yyyy/MM/dd").format(new Date());
        String url = fileStorageService.of(file).setPath(format).upload().getUrl();
        UploadResult uploadResult = new UploadResult();
        uploadResult.setUrl(url);
        return uploadResult;
    }

    private void validateImageFile(MultipartFile file) {
        ThrowUtils.throwIf(file == null, ErrorCode.PARAMS_ERROR, "文件不能为空");
        long fileSize = file.getSize();
        ThrowUtils.throwIf(fileSize > 1024 * 1024 * 4, ErrorCode.PARAMS_ERROR, "文件大小不能超过4M");
        String suffix = FileUtil.getSuffix(file.getOriginalFilename());//文件名后缀
        final List<String> ALLOW_FORMAT_LIST = List.of("png", "jpg", "jpeg", "gif", "webp");
        ThrowUtils.throwIf(!ALLOW_FORMAT_LIST.contains(suffix), ErrorCode.PARAMS_ERROR, "文件格式错误");
    }

}
