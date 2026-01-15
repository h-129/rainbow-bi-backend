package com.okcl.rainbowbibackend.model.dto;

import lombok.Data;

@Data
public class UserRegisterDto {
    private String username;
    private String password;
    private String confirmPassword;
}
