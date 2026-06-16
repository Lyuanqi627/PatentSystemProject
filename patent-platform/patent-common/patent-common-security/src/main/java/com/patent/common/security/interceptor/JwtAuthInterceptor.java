package com.patent.common.security.interceptor;

import com.patent.common.core.constant.PatentConstants;
import com.patent.common.core.exception.ForbiddenException;
import com.patent.common.core.exception.UnauthorizedException;
import com.patent.common.security.annotation.RequireAdmin;
import com.patent.common.security.annotation.RequireLogin;
import com.patent.common.security.annotation.SkipAuth;
import com.patent.common.security.auth.LoginUser;
import com.patent.common.security.auth.SecurityHolder;
import com.patent.common.security.util.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * JWT 认证拦截器
 */
public class JwtAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 非处理器方法直接放行
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        // @SkipAuth 跳过认证
        if (handlerMethod.hasMethodAnnotation(SkipAuth.class)
                || handlerMethod.getBeanType().isAnnotationPresent(SkipAuth.class)) {
            return true;
        }

        // 没有 @RequireLogin 且没有 @RequireAdmin 时放行（默认非强制）
        boolean requireLogin = handlerMethod.hasMethodAnnotation(RequireLogin.class)
                || handlerMethod.getBeanType().isAnnotationPresent(RequireLogin.class);
        boolean requireAdmin = handlerMethod.hasMethodAnnotation(RequireAdmin.class)
                || handlerMethod.getBeanType().isAnnotationPresent(RequireAdmin.class);

        if (!requireLogin && !requireAdmin) {
            return true;
        }

        // 解析 Token
        String authHeader = request.getHeader(PatentConstants.TOKEN_HEADER);
        if (authHeader == null || authHeader.isBlank()) {
            throw new UnauthorizedException("未登录，请先认证");
        }

        String token = JwtUtils.resolveToken(authHeader);
        if (token == null || token.isBlank()) {
            throw new UnauthorizedException("Token 格式错误");
        }

        LoginUser loginUser = JwtUtils.getLoginUser(token);
        SecurityHolder.set(loginUser);

        // @RequireAdmin 校验
        if (requireAdmin && !Boolean.TRUE.equals(loginUser.getIsAdmin())) {
            SecurityHolder.clear();
            throw new ForbiddenException("需要超级管理员权限");
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        SecurityHolder.clear();
    }
}
