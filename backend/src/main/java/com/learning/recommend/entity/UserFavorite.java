package com.learning.recommend.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.learning.recommend.enums.ResourceType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户收藏实体
 */
@Data
@TableName("t_user_favorite")
public class UserFavorite implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Long resourceId;

    private String resourceType;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
