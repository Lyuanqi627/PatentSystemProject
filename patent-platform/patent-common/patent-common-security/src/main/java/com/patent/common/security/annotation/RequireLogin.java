package com.patent.common.security.annotation;

import java.lang.annotation.*;

/**
 * 需要登录认证（放在类或方法上）
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireLogin {
}

