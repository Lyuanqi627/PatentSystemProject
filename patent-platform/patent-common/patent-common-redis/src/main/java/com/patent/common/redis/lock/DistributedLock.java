package com.patent.common.redis.lock;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

/**
 * 分布式锁注解（基于 Redisson）
 * <p>
 * 使用方式: @DistributedLock(key = "patent:lock:order:#{orderId}", waitTime = 3)
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DistributedLock {

    /** 锁的 key，支持 SpEL 表达式 */
    String key();

    /** 等待时间（获取锁的超时时间） */
    long waitTime() default 5;

    /** 锁自动释放时间 */
    long leaseTime() default -1;

    /** 时间单位 */
    TimeUnit timeUnit() default TimeUnit.SECONDS;
}
