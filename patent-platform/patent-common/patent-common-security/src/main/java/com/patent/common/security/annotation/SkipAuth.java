package com.patent.common.security.annotation;

import java.lang.annotation.*;

/**
 * 跳过认证（配合拦截器白名单使用）
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SkipAuth {
}

