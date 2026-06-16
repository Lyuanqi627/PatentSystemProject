package com.patent.common.core.exception;

import lombok.Getter;

/**
 * 基础异常
 */
@Getter
public class BaseException extends RuntimeException {

    private final Integer code;
    private final String message;

    public BaseException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BaseException(String message) {
        this(500, message);
    }
}
