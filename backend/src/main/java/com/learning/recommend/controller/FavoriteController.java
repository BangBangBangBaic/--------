package com.learning.recommend.controller;

import com.learning.recommend.dto.ApiResponse;
import com.learning.recommend.dto.PageResult;
import com.learning.recommend.dto.request.FavoriteRequest;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.service.FavoriteService;
import com.learning.recommend.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 收藏接口
 */
@Tag(name = "收藏模块", description = "收藏/取消收藏/收藏列表")
@RestController
@RequestMapping("/api/v1/favorite")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;
    private final JwtUtil jwtUtil;

    @Operation(summary = "添加收藏")
    @PostMapping
    public ApiResponse<Void> addFavorite(
            @Valid @RequestBody FavoriteRequest request,
            HttpServletRequest httpRequest) {
        Long userId = requireUserId(httpRequest);
        favoriteService.addFavorite(userId, request);
        return ApiResponse.success();
    }

    @Operation(summary = "取消收藏")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> removeFavorite(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        Long userId = requireUserId(httpRequest);
        favoriteService.removeFavorite(userId, id);
        return ApiResponse.success();
    }

    @Operation(summary = "收藏列表")
    @GetMapping("/list")
    public ApiResponse<PageResult<ResourceDetailResponse>> listFavorites(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int size,
            HttpServletRequest httpRequest) {
        Long userId = requireUserId(httpRequest);
        return ApiResponse.success(favoriteService.listFavorites(userId, page, size));
    }

    private Long requireUserId(HttpServletRequest request) {
        String token = jwtUtil.resolveToken(request);
        if (token == null || !jwtUtil.validateToken(token)) {
            throw new RuntimeException("未登录或 Token 已过期");
        }
        return jwtUtil.getUserIdFromToken(token);
    }
}
