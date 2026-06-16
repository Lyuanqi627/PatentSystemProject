package com.patent.auth.controller;

import com.patent.common.core.domain.R;
import com.patent.common.security.annotation.SkipAuth;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "认证管理")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Operation(summary = "登录")
    @SkipAuth
    @PostMapping("/login")
    public R<Map<String, Object>> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        // TODO: 实现登录逻辑
        return R.ok(Map.of("token", "placeholder-token"));
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/userinfo")
    public R<Map<String, Object>> getUserInfo() {
        // TODO: 从 Token 解析并返回用户信息
        return R.ok(Map.of(
                "username", "admin",
                "nickname", "管理员",
                "avatar", ""
        ));
    }

    @Operation(summary = "退出登录")
    @PostMapping("/logout")
    public R<Void> logout() {
        return R.ok();
    }
}
