package com.learning.recommend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

/**
 * 搜索请求
 */
@Data
public class SearchRequest {

    /** 搜索关键词 */
    private String keyword;

    /** 资源类型过滤 BOOK/WEBSITE/BLOG */
    private String resourceType;

    /** 分类过滤 */
    private String category;

    /** 难度过滤 */
    private Integer difficulty;

    /** 排序字段: rating / recommendScore / createdAt */
    private String sortBy = "recommendScore";

    /** 排序方向: asc / desc */
    private String sortOrder = "desc";

    @Min(value = 1, message = "页码最小为 1")
    private Integer page = 1;

    @Min(value = 1, message = "每页大小最小为 1")
    @Max(value = 100, message = "每页大小最大为 100")
    private Integer size = 20;
}
