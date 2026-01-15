package com.okcl.rainbowbibackend.model.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class EditUserRequest implements Serializable {
    /**
     * 用户ID
     */
    private Long id;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码（BCrypt加密）
     */
    private String password;

    /**
     * 昵称
     */
    private String nickname;

    /**
     * 头像URL
     */
    private String avatarUrl;

    /**
     * 性别：0-男，1-女，2-保密
     */
    private Integer gender;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 状态：0-正常，1-禁用
     */
    private Integer userStatus;

    /**
     * 用户角色：0-普通用户，1-管理员
     */
    private Integer userRole;
}
