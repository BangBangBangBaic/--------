package com.learning.recommend.controller;

import com.learning.recommend.dto.ApiResponse;
import com.learning.recommend.dto.request.RecommendRequest;
import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.dto.response.RecommendResponse;
import com.learning.recommend.service.LearningPathService;
import com.learning.recommend.service.RecommendService;
import com.learning.recommend.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 推荐接口
 */
@Tag(name = "推荐模块", description = "资源推荐与学习路线")
@RestController
@RequestMapping("/api/v1/recommend")
@RequiredArgsConstructor
public class RecommendController {

    private final RecommendService recommendService;
    private final LearningPathService learningPathService;
    private final JwtUtil jwtUtil;

    @Operation(summary = "根据需求获取推荐资源")
    @PostMapping
    public ApiResponse<RecommendResponse> recommend(
            @Valid @RequestBody RecommendRequest request,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        return ApiResponse.success(recommendService.recommend(request, userId));
    }

    @Operation(summary = "获取学习路线详情")
    @GetMapping("/path/{id}")
    public ApiResponse<LearningPathResponse> getPath(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        return ApiResponse.success(learningPathService.getPathDetail(id, userId));
    }

    private Long extractUserId(HttpServletRequest request) {
        try {
            String token = jwtUtil.resolveToken(request);
            if (token != null && jwtUtil.validateToken(token)) {
                return jwtUtil.getUserIdFromToken(token);
            }
        } catch (Exception ignored) {}
        return null;
    }
}
