package com.okcl.rainbowbibackend.aop;

import com.okcl.rainbowbibackend.annotation.AuthCheck;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.enums.UserRoleEnum;
import com.okcl.rainbowbibackend.exception.BusinessException;
import com.okcl.rainbowbibackend.model.vo.UserVo;
import com.okcl.rainbowbibackend.service.UserService;
import jakarta.annotation.Resource;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuthInterceptor {
    @Resource
    private UserService userService;

    @Around("@annotation(authCheck)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthCheck authCheck) throws Throwable {
        String requiredRole = authCheck.hasRole();
        UserRoleEnum enumByValue = UserRoleEnum.getEnumByValue(requiredRole);
        // 如果没有设置角色要求，则直接放行
        if (enumByValue == null) {
            return joinPoint.proceed();
        }
        UserVo userInfo = userService.getUserInfo();
        Integer currentUserRoleCode = userInfo.getUserRole();//当前登录角色的权限
        UserRoleEnum userRoleEnum = UserRoleEnum.getEnumByCode(currentUserRoleCode);
        if (userRoleEnum == null) {
            throw new BusinessException(ErrorCode.NOT_AUTH_ERROR);
        }
        if (UserRoleEnum.ADMIN.equals(enumByValue) && !UserRoleEnum.ADMIN.equals(userRoleEnum)) {
            throw new BusinessException(ErrorCode.NOT_AUTH_ERROR);
        }
        // 权限校验通过，继续执行原方法
        return joinPoint.proceed();
    }
}
