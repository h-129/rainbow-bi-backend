package com.okcl.rainbowbibackend.interceptor;

import com.okcl.rainbowbibackend.constant.UserConstant;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import com.okcl.rainbowbibackend.properties.JwtProperties;
import com.okcl.rainbowbibackend.utils.JwtUtils;
import com.okcl.rainbowbibackend.utils.UserHolder;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录拦截器
 */
@Component
@Slf4j
public class LoginInterceptor implements HandlerInterceptor {
    @Resource
    private JwtProperties jwtProperties;

    /**
     * 在请求处理之前进行调用
     *
     * @param request  HTTP请求对象，包含客户端发送的请求信息
     * @param response HTTP响应对象，用于向客户端发送响应
     * @param handler  处理器对象，即将要执行的Controller方法
     * @return boolean 返回true表示继续执行后续拦截器和目标方法，返回false表示中断执行
     * @throws Exception 处理过程中可能抛出的异常
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //非动态方法
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        String requestURI = request.getRequestURI();
        log.info("拦截到请求: {}", requestURI);
        //从请求头中获取token
        String token = request.getHeader(jwtProperties.getHeader());
        if (token == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN_ERROR);
        }
        log.info("token:{}", token);
        //处理令牌
        String t = token.split(" ")[1];
        log.info("t:{}", t);
        Claims claims = JwtUtils.parseJWT(jwtProperties.getSecretKey(), t);
        if (claims != null) {
            Long userId = Long.valueOf(claims.get(UserConstant.USER_ID).toString());
            UserHolder.saveUser(userId);
        }
        return true;
    }

    /**
     * 在整个请求处理完成之后调用，包括渲染视图之后
     * 主要用于资源清理工作
     *
     * @param request  HTTP请求对象，包含客户端发送的请求信息
     * @param response HTTP响应对象，用于向客户端发送响应
     * @param handler  处理器对象，即已执行的Controller方法
     * @param ex       请求处理过程中抛出的异常，如果没有异常则为null
     * @throws Exception 处理过程中可能抛出的异常
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        log.info("afterCompletion");
        UserHolder.removeUser();
    }

}
