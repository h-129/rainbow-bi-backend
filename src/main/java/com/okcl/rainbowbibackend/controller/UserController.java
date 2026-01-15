package com.okcl.rainbowbibackend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.okcl.rainbowbibackend.annotation.AuthCheck;
import com.okcl.rainbowbibackend.common.Result;
import com.okcl.rainbowbibackend.common.ResultUtils;
import com.okcl.rainbowbibackend.model.dto.UserLoginDto;
import com.okcl.rainbowbibackend.model.dto.UserQueryDto;
import com.okcl.rainbowbibackend.model.dto.UserRegisterDto;
import com.okcl.rainbowbibackend.model.request.EditUserRequest;
import com.okcl.rainbowbibackend.model.request.ResetPwdRequest;
import com.okcl.rainbowbibackend.model.vo.UserLoginVo;
import com.okcl.rainbowbibackend.model.vo.UserVo;
import com.okcl.rainbowbibackend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 */
@Tag(name = "用户接口")
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;

    /**
     * 用户登录
     *
     * @return
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<UserLoginVo> login(@RequestBody UserLoginDto userLoginDto) {
        UserLoginVo userLoginVo = userService.login(userLoginDto);
        return ResultUtils.success(userLoginVo);
    }

    /**
     * 用户注册
     *
     * @return
     */
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<Boolean> register(@RequestBody UserRegisterDto userRegisterDto) {
        Boolean result = userService.register(userRegisterDto);
        return ResultUtils.success(result);
    }

    /**
     * 获取用户列表
     *
     * @param userQueryDto
     * @return
     */
    @Operation(summary = "获取用户列表")
    @AuthCheck(hasRole = "admin")
    @PostMapping("/list")
    public Result<Page<UserVo>> list(@RequestBody UserQueryDto userQueryDto) {
        Page<UserVo> userVoPage = userService.queryUserList(userQueryDto);
        return ResultUtils.success(userVoPage);
    }

    /**
     * 获取用户信息
     *
     * @return
     */
    @Operation(summary = "获取用户信息")
    @GetMapping("/info")
    public Result<UserVo> getUserInfo() {
        UserVo userVo = userService.getUserInfo();
        return ResultUtils.success(userVo);
    }

    /**
     * 修改用户信息
     *
     * @return
     */
    @Operation(summary = "修改用户信息")
    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody EditUserRequest editUserRequest) {
        Boolean result = userService.editUser(editUserRequest);
        return ResultUtils.success(result);
    }

    /**
     * 删除用户
     *
     * @param id 用户id
     * @return 删除结果
     */
    @Operation(summary = "删除用户")
    @AuthCheck(hasRole = "admin")
    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        Boolean result = userService.deleteUser(id);
        return ResultUtils.success(result);
    }

    /**
     * 重置密码
     *
     * @param resetPwdRequest 重置密码信息
     * @return 重置结果
     */
    @Operation(summary = "重置密码")
    @PutMapping("/resetPwd")
    public Result<Boolean> resetPwd(@RequestBody ResetPwdRequest resetPwdRequest) {
        Boolean result = userService.resetPwd(resetPwdRequest);
        return ResultUtils.success(result);
    }
}
