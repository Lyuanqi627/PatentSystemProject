package com.patent.common.security.auth;

import lombok.Data;

import java.io.Serializable;
import java.util.Set;

/**
 * 登录用户信息（存放于 Token / Request 上下文）
 */
@Data
public class LoginUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户 ID */
    private Long userId;
    /** 用户名 */
    private String username;
    /** 昵称 */
    private String nickname;
    /** 角色标识 */
    private Set<String> roles;
    /** 权限标识 */
    private Set<String> permissions;
    /** 是否为超级管理员 */
    private Boolean isAdmin;
}
