package com.okcl.rainbowbibackend.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.SecureUtil;
import com.okcl.rainbowbibackend.model.entity.User;
import com.okcl.rainbowbibackend.service.UserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class UserServiceImplTest {
    @Resource
    private UserService userService;

    @Test
    void login() {
        User user = new User();
        user.setUsername("admin");
        String password = SecureUtil.md5("123456");
        user.setPassword(password);
        user.setNickname("野猪凌梦");
        user.setAvatarUrl("https://web-home-www.oss-cn-beijing.aliyuncs.com/easy-admin-images/2025/12/10/69395920cd939b7c84fa3ab4.jpg");
        user.setGender(1);
        user.setPhone("12345678901");
        user.setEmail("2084626703@qq.com");
        user.setUserRole(1);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());
        userService.save(user);
    }

    @Test
    void register() {
        String nickName = RandomUtil.randomString(6);
        System.out.println(nickName);
    }
}