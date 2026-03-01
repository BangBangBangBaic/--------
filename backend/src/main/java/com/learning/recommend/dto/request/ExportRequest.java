package com.learning.recommend.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 导出请求
 */
@Data
public class ExportRequest {

    /** 导出格式: pdf / word */
    @NotNull(message = "导出格式不能为空")
    private String format;

    /** 要导出的资源 ID 列表 */
    @NotEmpty(message = "资源列表不能为空")
    private List<Long> resourceIds;

    /** 资源类型 */
    private List<String> resourceTypes;

    /** 是否包含学习路线 */
    private Boolean includeLearningPath = true;

    /** 学习路线 ID */
    private Long learningPathId;
}
