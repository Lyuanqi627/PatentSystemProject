package com.patent.common.security.util;

import com.patent.common.security.auth.LoginUser;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * JWT 工具类
 * <p>
 * 生产环境密钥应从配置中心 / 环境变量获取
 */
@Slf4j
public class JwtUtils {

    /** 默认密钥（开发环境），生产环境务必替换！ */
    private static final String SECRET = "PatEntPlatforM2024SecrEtKeyForJwtTokenPatEntPlatforM";

    /** 令牌前缀 */
    private static final String TOKEN_PREFIX = "Bearer ";

    /** 过期时间（毫秒），默认 12 小时 */
    private static final long EXPIRATION = 12 * 60 * 60 * 1000L;

    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    private JwtUtils() {}

    /**
     * 生成 Token
     */
    public static String createToken(LoginUser loginUser) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .subject(loginUser.getUserId().toString())
                .claim("username", loginUser.getUsername())
                .claim("nickname", loginUser.getNickname())
                .claim("isAdmin", loginUser.getIsAdmin())
                .issuedAt(new Date(now))
                .expiration(new Date(now + EXPIRATION))
                .signWith(KEY)
                .compact();
    }

    /**
     * 解析 Token
     */
    public static Claims parseToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (ExpiredJwtException e) {
            throw new io.jsonwebtoken.security.SecurityException("Token 已过期");
        } catch (JwtException e) {
            throw new io.jsonwebtoken.security.SecurityException("Token 无效");
        }
    }

    /**
     * 从完整 Authorization 头中提取 Token
     */
    public static String resolveToken(String authorization) {
        if (authorization != null && authorization.startsWith(TOKEN_PREFIX)) {
            return authorization.substring(TOKEN_PREFIX.length());
        }
        return null;
    }

    /**
     * 验证 Token 是否有效
     */
    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 从 Token 中提取 LoginUser
     */
    public static LoginUser getLoginUser(String token) {
        Claims claims = parseToken(token);
        LoginUser user = new LoginUser();
        user.setUserId(Long.valueOf(claims.getSubject()));
        user.setUsername(claims.get("username", String.class));
        user.setNickname(claims.get("nickname", String.class));
        user.setIsAdmin(claims.get("isAdmin", Boolean.class));
        return user;
    }
}
