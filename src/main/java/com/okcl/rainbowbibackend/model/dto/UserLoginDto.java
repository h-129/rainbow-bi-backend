package com.okcl.rainbowbibackend.model.dto;

import lombok.Data;

/**
 * 用户登录DTO
 */
@Data
public class UserLoginDto {
    private String username;
    private String password;
    private String code;
    private String uuid;
}
