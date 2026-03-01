package com.learning.recommend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.recommend.entity.LearningPath;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 学习路线 Mapper
 */
@Mapper
public interface LearningPathMapper extends BaseMapper<LearningPath> {

    @Select("""
        SELECT * FROM t_learning_path
        WHERE is_deleted = 0
          AND (name LIKE CONCAT('%', #{keyword}, '%')
               OR category LIKE CONCAT('%', #{keyword}, '%')
               OR description LIKE CONCAT('%', #{keyword}, '%'))
        ORDER BY id DESC
        LIMIT #{limit}
    """)
    List<LearningPath> searchByKeyword(@Param("keyword") String keyword, @Param("limit") int limit);
}
