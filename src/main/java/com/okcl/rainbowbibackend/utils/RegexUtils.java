package com.okcl.rainbowbibackend.utils;

public class RegexUtils {
    // 用户名正则校验
    public static boolean isValidUsername(String username) {
        return username != null && username.matches("^[a-zA-Z][a-zA-Z0-9_]*$");
    }
}
