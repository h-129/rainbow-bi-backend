package com.okcl.rainbowbibackend.utils;

/**
 * 用户工具类
 */
public class UserHolder {
    private static final ThreadLocal<Long> tl = new ThreadLocal<>();

    /**
     * 保存用户
     */
    public static void saveUser(Long userId) {
        tl.set(userId);
    }

    /**
     * 获取用户
     */
    public static Long getUser() {
        return tl.get();
    }

    /**
     * 删除用户
     */
    public static void removeUser() {
        tl.remove();
    }
}
