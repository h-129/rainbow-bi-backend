package com.okcl.rainbowbibackend.model.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class ResetPwdRequest implements Serializable {
    private String oldPassword;
    private String newPassword;
    private String confirmPassword;
}
