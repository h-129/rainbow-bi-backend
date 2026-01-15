package com.okcl.rainbowbibackend.model.vo;

import lombok.Data;

@Data
public class UserLoginVo {
    private String token;
    private String refreshToken;
}
