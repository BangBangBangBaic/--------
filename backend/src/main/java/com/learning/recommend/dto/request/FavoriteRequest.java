package com.learning.recommend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 收藏请求
 */
@Data
public class FavoriteRequest {

    @NotNull(message = "资源 ID 不能为空")
    private Long resourceId;

    @NotBlank(message = "资源类型不能为空")
    private String resourceType;
}
