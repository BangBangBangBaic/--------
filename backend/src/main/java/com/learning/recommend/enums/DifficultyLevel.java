package com.learning.recommend.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 难度等级枚举
 */
@Getter
@AllArgsConstructor
public enum DifficultyLevel {

    BEGINNER(1, "入门"),
    INTERMEDIATE(2, "进阶"),
    ADVANCED(3, "高级");

    @EnumValue
    @JsonValue
    private final int code;
    private final String label;

    public static DifficultyLevel fromCode(int code) {
        for (DifficultyLevel level : values()) {
            if (level.code == code) {
                return level;
            }
        }
        throw new IllegalArgumentException("未知难度等级: " + code);
    }
}
