package com.okcl.rainbowbibackend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.okcl.rainbowbibackend.model.dto.UserLoginDto;
import com.okcl.rainbowbibackend.model.dto.UserQueryDto;
import com.okcl.rainbowbibackend.model.dto.UserRegisterDto;
import com.okcl.rainbowbibackend.model.entity.User;
import com.okcl.rainbowbibackend.model.request.EditUserRequest;
import com.okcl.rainbowbibackend.model.request.ResetPwdRequest;
import com.okcl.rainbowbibackend.model.vo.UserLoginVo;
import com.okcl.rainbowbibackend.model.vo.UserVo;

/**
 * @author 20846
 * @description 针对表【user(用户表)】的数据库操作Service
 * @createDate 2025-12-10 18:48:53
 */
public interface UserService extends IService<User> {
    /**
     * 登录
     *
     * @param userLoginDto 登录信息
     **/
    UserLoginVo login(UserLoginDto userLoginDto);

    /**
     * 注册
     *
     * @param userRegisterDto 注册信息
     **/
    Boolean register(UserRegisterDto userRegisterDto);

    /**
     * 查询用户列表
     *
     * @param userQueryDto 查询条件
     **/
    Page<UserVo> queryUserList(UserQueryDto userQueryDto);

    /**
     * 获取用户信息
     **/
    UserVo getUserInfo();

    /**
     * 修改用户信息
     *
     * @param editUserRequest 修改信息
     **/
    Boolean editUser(EditUserRequest editUserRequest);

    /**
     * 删除用户
     *
     * @param id 用户id
     **/
    Boolean deleteUser(Long id);

    /**
     * 重置密码
     *
     * @param resetPwdRequest 重置密码信息
     **/
    Boolean resetPwd(ResetPwdRequest resetPwdRequest);
}
