package com.learning.recommend.dto.response;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 学习路线响应
 */
@Data
public class LearningPathResponse {

    private Long id;
    private String name;
    private String description;
    private String category;

    /** 步骤列表 */
    private List<PathStep> steps;

    @Data
    public static class PathStep {
        private Integer order;
        private String title;
        private List<ResourceDetailResponse> resources;
    }
}
