package com.learning.recommend.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.learning.recommend.dto.request.LoginRequest;
import com.learning.recommend.dto.request.RegisterRequest;
import com.learning.recommend.dto.response.AuthResponse;
import com.learning.recommend.entity.User;
import com.learning.recommend.exception.BusinessException;
import com.learning.recommend.mapper.UserMapper;
import com.learning.recommend.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 认证服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * 用户注册
     */
    public AuthResponse register(RegisterRequest request) {
        // 检查用户名是否已存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, request.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("用户名已存在");
        }

        // 创建用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setAvatar("https://api.dicebear.com/7.x/initials/svg?seed=" + request.getUsername());
        userMapper.insert(user);

        log.info("用户注册成功: {}", user.getUsername());
        return buildAuthResponse(user);
    }

    /**
     * 用户登录
     */
    public AuthResponse login(LoginRequest request) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, request.getUsername());
        User user = userMapper.selectOne(wrapper);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }

        log.info("用户登录成功: {}", user.getUsername());
        return buildAuthResponse(user);
    }

    /**
     * 根据 ID 获取用户
     */
    public User getUserById(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return user;
    }

    private AuthResponse buildAuthResponse(User user) {
        AuthResponse response = new AuthResponse();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setAccessToken(jwtUtil.generateAccessToken(user.getId(), user.getUsername()));
        response.setRefreshToken(jwtUtil.generateRefreshToken(user.getId(), user.getUsername()));
        response.setExpiresIn(jwtUtil.getAccessTokenExpiration());
        return response;
    }
}
