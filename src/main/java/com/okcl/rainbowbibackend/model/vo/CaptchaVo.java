package com.okcl.rainbowbibackend.model.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * 验证码VO
 */
@Data
public class CaptchaVo implements Serializable {
    private String uuid;
    private String img;
}
