package com.learning.recommend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 推荐请求
 */
@Data
public class RecommendRequest {

    @NotBlank(message = "关键词不能为空")
    private String keyword;

    /** 分类（前端/后端/算法等） */
    private String category;

    /** 难度 1入门 2进阶 3高级 */
    @Min(value = 1, message = "难度最低为 1")
    @Max(value = 3, message = "难度最高为 3")
    private Integer difficulty;

    /** 资源类型过滤 BOOK/WEBSITE/BLOG */
    private List<String> resourceTypes;

    /** 返回数量限制 */
    @Min(value = 1, message = "limit 最小为 1")
    @Max(value = 50, message = "limit 最大为 50")
    private Integer limit = 20;
}
