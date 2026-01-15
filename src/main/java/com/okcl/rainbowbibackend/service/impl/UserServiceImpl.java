package com.okcl.rainbowbibackend.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.okcl.rainbowbibackend.constant.RedisConstant;
import com.okcl.rainbowbibackend.constant.UserConstant;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.enums.UserRoleEnum;
import com.okcl.rainbowbibackend.exception.BusinessException;
import com.okcl.rainbowbibackend.mapper.UserMapper;
import com.okcl.rainbowbibackend.model.dto.UserLoginDto;
import com.okcl.rainbowbibackend.model.dto.UserQueryDto;
import com.okcl.rainbowbibackend.model.dto.UserRegisterDto;
import com.okcl.rainbowbibackend.model.entity.User;
import com.okcl.rainbowbibackend.model.request.EditUserRequest;
import com.okcl.rainbowbibackend.model.request.ResetPwdRequest;
import com.okcl.rainbowbibackend.model.vo.UserLoginVo;
import com.okcl.rainbowbibackend.model.vo.UserVo;
import com.okcl.rainbowbibackend.properties.JwtProperties;
import com.okcl.rainbowbibackend.service.UserService;
import com.okcl.rainbowbibackend.utils.JwtUtils;
import com.okcl.rainbowbibackend.utils.RegexUtils;
import com.okcl.rainbowbibackend.utils.ThrowUtils;
import com.okcl.rainbowbibackend.utils.UserHolder;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.*;

/**
 * @author 20846
 * @description 针对表【user(用户表)】的数据库操作Service实现
 * @createDate 2025-12-10 18:48:53
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private final static String DEFAULT_AVATAR = "https://web-home-www.oss-cn-beijing.aliyuncs.com/easy-admin-images/2025/12/01/692cffd3a271cd0abb1a550d.png";
    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param userLoginDto 登录信息
     **/
    @Override
    public UserLoginVo login(UserLoginDto userLoginDto) {
        if (ObjectUtils.isEmpty(userLoginDto)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        //校验
        String username = userLoginDto.getUsername();
        ThrowUtils.throwIf(username.length() < 4 || username.length() > 16, ErrorCode.PARAMS_ERROR, "用户名长度不能小于4位并且不能大于16位");
        boolean validUsername = RegexUtils.isValidUsername(username);
        ThrowUtils.throwIf(!validUsername, ErrorCode.PARAMS_ERROR, "用户名格式错误");
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        User user = this.getOne(queryWrapper);
        ThrowUtils.throwIf(ObjectUtils.isEmpty(user), ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        //md5加密
        String password = SecureUtil.md5(userLoginDto.getPassword());
        ThrowUtils.throwIf(!password.equals(user.getPassword()), ErrorCode.NOT_FOUND_ERROR, "密码错误");
        //校验验证码
        String code = userLoginDto.getCode();
        String uuid = userLoginDto.getUuid();
        String key = RedisConstant.LOGIN_CODE_KEY + uuid;
        String redisCode = stringRedisTemplate.opsForValue().get(key);
        ThrowUtils.throwIf(ObjectUtils.isEmpty(redisCode), ErrorCode.NOT_FOUND_ERROR, "验证码已过期");
        ThrowUtils.throwIf(!redisCode.equals(code), ErrorCode.NOT_FOUND_ERROR, "验证码错误");
        if (user.getUserStatus() == 1) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "用户被禁用");
        }
        UserLoginVo userLoginVo = new UserLoginVo();
        //生成token
        Map<String, Object> claims = new HashMap<>();
        claims.put(UserConstant.USER_ID, user.getId());
        String token = JwtUtils.createJWT(jwtProperties.getSecretKey(), jwtProperties.getTtlMillis(), claims);
        String simpleUUID = IdUtil.simpleUUID();
        userLoginVo.setToken(token);
        userLoginVo.setRefreshToken(simpleUUID);
        return userLoginVo;
    }

    /**
     * 注册
     *
     * @param userRegisterDto 注册信息
     **/
    @Override
    public Boolean register(UserRegisterDto userRegisterDto) {
        ThrowUtils.throwIf(ObjectUtils.isEmpty(userRegisterDto), ErrorCode.PARAMS_ERROR);
        //先查询是否已存在
        String username = userRegisterDto.getUsername();
        ThrowUtils.throwIf(!RegexUtils.isValidUsername(username), ErrorCode.PARAMS_ERROR, "用户名格式错误");
        //用户名大于大于等于5位小于等于16位
        ThrowUtils.throwIf(username.length() < 5 || username.length() > 16, ErrorCode.PARAMS_ERROR, "用户名长度不能小于5位并且不能大于16位");
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);
        User user = this.getOne(queryWrapper);
        ThrowUtils.throwIf(!ObjectUtils.isEmpty(user), ErrorCode.OPERATION_ERROR, "用户已存在");
        //校验密码
        String password = userRegisterDto.getPassword();
        ThrowUtils.throwIf(password.length() < 6 || password.length() > 16, ErrorCode.OPERATION_ERROR, "密码长度不能小于6位并且不能大于16位");
        ThrowUtils.throwIf(!password.equals(userRegisterDto.getConfirmPassword()), ErrorCode.OPERATION_ERROR, "密码不一致");
        User userDb = new User();
        String passwordDb = SecureUtil.md5(password);
        userDb.setUsername(username);
        userDb.setPassword(passwordDb);
        //生成随机昵称
        String nickName = RandomUtil.randomString(6);
        userDb.setNickname(nickName);
        userDb.setAvatarUrl(DEFAULT_AVATAR);
        userDb.setGender(2);
        boolean save = this.save(userDb);
        ThrowUtils.throwIf(!save, ErrorCode.OPERATION_ERROR, "注册用户失败");
        return true;
    }

    /**
     * 查询用户列表
     *
     * @param userQueryDto 查询条件
     **/
    @Override
    public Page<UserVo> queryUserList(UserQueryDto userQueryDto) {
        ThrowUtils.throwIf(ObjectUtils.isEmpty(userQueryDto), ErrorCode.PARAMS_ERROR);
        //创建分页对象
        Page<User> page = new Page<>(userQueryDto.getPageNum(), userQueryDto.getPageSize());
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        if (!ObjectUtils.isEmpty(userQueryDto.getUsername())) {
            queryWrapper.like(User::getUsername, userQueryDto.getUsername());
        }
        if (!ObjectUtils.isEmpty(userQueryDto.getNickname())) {
            queryWrapper.like(User::getNickname, userQueryDto.getNickname());
        }
        Page<User> userPage = this.page(page, queryWrapper);
        Page<UserVo> userVoPage = new Page<>(userPage.getCurrent(), userPage.getSize(), userPage.getTotal());
        List<UserVo> userVoList = new ArrayList<>();
        Optional.ofNullable(userPage.getRecords()).orElse(new ArrayList<>())
                .forEach(user -> {
                    UserVo userVo = new UserVo();
                    BeanUtils.copyProperties(user, userVo);
                    userVoList.add(userVo);
                });
        userVoPage.setRecords(userVoList);
        return userVoPage;
    }

    /**
     * 获取用户信息
     **/
    @Override
    public UserVo getUserInfo() {
        //获取当前线程中的用户信息
        Long userId = UserHolder.getUser();
        User user = this.getById(userId);
        if (ObjectUtils.isEmpty(user)) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        }
        UserVo userVo = new UserVo();
        BeanUtils.copyProperties(user, userVo);
        return userVo;
    }

    /**
     * 修改用户信息
     *
     * @param editUserRequest 修改信息
     **/
    @Override
    public Boolean editUser(EditUserRequest editUserRequest) {
        if (ObjectUtils.isEmpty(editUserRequest)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Long id = editUserRequest.getId();
        ThrowUtils.throwIf(ObjectUtils.isEmpty(id) || id <= 0, ErrorCode.PARAMS_ERROR);
        ThrowUtils.throwIf(ObjectUtils.isEmpty(this.getById(id)), ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        //如果当前登录用户不是管理员 禁止修改角色
        Long currentUser = UserHolder.getUser();
        Integer userRole = this.getById(currentUser).getUserRole();
        if (!UserRoleEnum.ADMIN.equals(UserRoleEnum.getEnumByCode(userRole)) && editUserRequest.getUserRole() != null) {
            throw new BusinessException(ErrorCode.NOT_AUTH_ERROR, "非法操作");
        }
        //如果当前登录用户不是管理员 禁止修改用户状态
        if (!UserRoleEnum.ADMIN.equals(UserRoleEnum.getEnumByCode(userRole)) && editUserRequest.getUserStatus() != null) {
            throw new BusinessException(ErrorCode.NOT_AUTH_ERROR, "非法操作");
        }
        User user = new User();
        BeanUtils.copyProperties(editUserRequest, user);
        boolean update = this.updateById(user);
        if (!update) {
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "修改用户信息失败");
        }
        return true;
    }

    /**
     * 删除用户
     *
     * @param id 用户id
     **/
    @Override
    public Boolean deleteUser(Long id) {
        ThrowUtils.throwIf(ObjectUtils.isEmpty(id) || id <= 0, ErrorCode.PARAMS_ERROR);
        User user = this.getById(id);
        ThrowUtils.throwIf(ObjectUtils.isEmpty(user), ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        boolean res = this.removeById(id);
        ThrowUtils.throwIf(!res, ErrorCode.OPERATION_ERROR, "删除用户失败");
        return true;
    }

    /**
     * 重置密码
     *
     * @param resetPwdRequest 重置密码信息
     **/
    @Override
    public Boolean resetPwd(ResetPwdRequest resetPwdRequest) {
        ThrowUtils.throwIf(ObjectUtils.isEmpty(resetPwdRequest), ErrorCode.PARAMS_ERROR);
        Long userId = UserHolder.getUser();//获取当前线程中的用户信息
        User user = this.getById(userId);
        ThrowUtils.throwIf(ObjectUtils.isEmpty(user), ErrorCode.NOT_FOUND_ERROR, "用户不存在");
        String oldPassword = resetPwdRequest.getOldPassword();
        boolean b = SecureUtil.md5(oldPassword).equals(user.getPassword());
        ThrowUtils.throwIf(!b, ErrorCode.OPERATION_ERROR, "旧密码错误");
        String newPassword = resetPwdRequest.getNewPassword();
        String confirmPassword = resetPwdRequest.getConfirmPassword();
        ThrowUtils.throwIf(!newPassword.equals(confirmPassword), ErrorCode.OPERATION_ERROR, "新密码不一致");
        String newPasswordDb = SecureUtil.md5(newPassword);
        User userDb = new User();
        userDb.setId(userId);
        userDb.setPassword(newPasswordDb);
        boolean update = this.updateById(userDb);
        ThrowUtils.throwIf(!update, ErrorCode.OPERATION_ERROR, "修改密码失败");
        return true;
    }

}




