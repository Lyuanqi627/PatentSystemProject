package com.patent.common.core.exception;

/**
 * 未认证异常 (401)
 */
public class UnauthorizedException extends BaseException {

    public UnauthorizedException(String message) {
        super(401, message);
    }
}
