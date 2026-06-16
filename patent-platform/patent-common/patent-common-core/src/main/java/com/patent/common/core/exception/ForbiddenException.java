package com.patent.common.core.exception;

/**
 * 无权限异常 (403)
 */
public class ForbiddenException extends BaseException {

    public ForbiddenException(String message) {
        super(403, message);
    }
}
