package com.learning.recommend.dto.response;

import lombok.Data;

/**
 * 认证响应（登录/注册）
 */
@Data
public class AuthResponse {

    private Long userId;
    private String username;
    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
}
