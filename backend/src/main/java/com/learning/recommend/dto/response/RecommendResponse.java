package com.learning.recommend.dto.response;

import lombok.Data;

import java.util.List;

/**
 * 推荐结果响应
 */
@Data
public class RecommendResponse {

    /** 学习路线 */
    private LearningPathResponse learningPath;

    /** 推荐资源列表 */
    private List<ResourceDetailResponse> resources;

    /** 资源总数 */
    private Integer total;
}
