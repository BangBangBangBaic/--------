package com.learning.recommend.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 学习路线实体
 */
@Data
@TableName(value = "t_learning_path", autoResultMap = true)
public class LearningPath implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String description;

    private String category;

    /**
     * 学习步骤（有序 JSON 数组）
     * 每个步骤格式: { "order": 1, "title": "步骤名", "resourceIds": [101, 201] }
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Map<String, Object>> steps;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableLogic
    private Integer isDeleted;
}
