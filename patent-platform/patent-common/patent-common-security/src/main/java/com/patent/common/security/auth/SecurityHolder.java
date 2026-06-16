package com.patent.common.security.auth;

import com.patent.common.core.exception.UnauthorizedException;

/**
 * 安全上下文持有者（基于 ThreadLocal）
 */
public class SecurityHolder {

    private static final ThreadLocal<LoginUser> CONTEXT = new ThreadLocal<>();

    public static void set(LoginUser user) {
        CONTEXT.set(user);
    }

    public static LoginUser get() {
        return CONTEXT.get();
    }

    public static LoginUser require() {
        LoginUser user = CONTEXT.get();
        if (user == null) {
            throw new UnauthorizedException("未登录或 Token 已过期");
        }
        return user;
    }

    public static Long getUserId() {
        LoginUser user = get();
        return user != null ? user.getUserId() : null;
    }

    public static Long requireUserId() {
        return require().getUserId();
    }

    public static String getUsername() {
        LoginUser user = get();
        return user != null ? user.getUsername() : null;
    }

    public static void clear() {
        CONTEXT.remove();
    }
}
