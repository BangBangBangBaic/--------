package com.learning.recommend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.recommend.entity.Blog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 技术博客 Mapper
 */
@Mapper
public interface BlogMapper extends BaseMapper<Blog> {

    @Select("""
        SELECT * FROM t_blog
        WHERE is_deleted = 0
          AND (title LIKE CONCAT('%', #{keyword}, '%')
               OR author LIKE CONCAT('%', #{keyword}, '%')
               OR description LIKE CONCAT('%', #{keyword}, '%')
               OR category LIKE CONCAT('%', #{keyword}, '%')
               OR tags LIKE CONCAT('%', #{keyword}, '%'))
        ORDER BY recommend_score DESC
        LIMIT #{limit}
    """)
    List<Blog> searchByKeyword(@Param("keyword") String keyword, @Param("limit") int limit);
}
