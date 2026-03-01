package com.learning.recommend.controller;

import com.learning.recommend.dto.ApiResponse;
import com.learning.recommend.dto.PageResult;
import com.learning.recommend.dto.request.SearchRequest;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.service.ResourceService;
import com.learning.recommend.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 资源管理接口
 */
@Tag(name = "资源模块", description = "资源详情与搜索")
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceService resourceService;
    private final JwtUtil jwtUtil;

    @Operation(summary = "获取资源详情")
    @GetMapping("/resource/{type}/{id}")
    public ApiResponse<ResourceDetailResponse> getDetail(
            @PathVariable String type,
            @PathVariable Long id,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        return ApiResponse.success(resourceService.getResourceDetail(type, id, userId));
    }

    @Operation(summary = "全文搜索资源")
    @GetMapping("/search")
    public ApiResponse<PageResult<ResourceDetailResponse>> search(
            SearchRequest request,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        return ApiResponse.success(resourceService.searchResources(request, userId));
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
