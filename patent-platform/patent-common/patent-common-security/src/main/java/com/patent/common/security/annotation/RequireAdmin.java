package com.patent.common.security.annotation;

import java.lang.annotation.*;

/**
 * 需要超级管理员角色
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireAdmin {
}

