package com.learning.recommend.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 资源类型枚举
 */
@Getter
@AllArgsConstructor
public enum ResourceType {

    BOOK("BOOK", "书籍"),
    WEBSITE("WEBSITE", "网站"),
    BLOG("BLOG", "博客");

    @EnumValue
    @JsonValue
    private final String code;
    private final String label;

    public static ResourceType fromCode(String code) {
        for (ResourceType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("未知资源类型: " + code);
    }
}
