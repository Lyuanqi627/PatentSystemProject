package com.patent.common.core.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应体
 */
@Data
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码 */
    private Integer code;
    /** 提示消息 */
    private String message;
    /** 数据 */
    private T data;

    private R() {}

    private R(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ==================== 成功 ====================

    public static <T> R<T> ok() {
        return new R<>(200, "操作成功", null);
    }

    public static <T> R<T> ok(T data) {
        return new R<>(200, "操作成功", data);
    }

    public static <T> R<T> ok(String message, T data) {
        return new R<>(200, message, data);
    }

    // ==================== 失败 ====================

    public static <T> R<T> fail() {
        return new R<>(500, "操作失败", null);
    }

    public static <T> R<T> fail(String message) {
        return new R<>(500, message, null);
    }

    public static <T> R<T> fail(Integer code, String message) {
        return new R<>(code, message, null);
    }

    public static <T> R<T> fail(Integer code, String message, T data) {
        return new R<>(code, message, data);
    }

    // ==================== 便捷判断 ====================

    public boolean isSuccess() {
        return code != null && code == 200;
    }
}
