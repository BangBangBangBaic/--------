package com.learning.recommend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.recommend.entity.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 书籍 Mapper
 */
@Mapper
public interface BookMapper extends BaseMapper<Book> {

    /**
     * 按关键词搜索书籍（标题/作者/描述/分类/标签模糊匹配）
     */
    @Select("""
        SELECT * FROM t_book
        WHERE is_deleted = 0
          AND (title LIKE CONCAT('%', #{keyword}, '%')
               OR author LIKE CONCAT('%', #{keyword}, '%')
               OR description LIKE CONCAT('%', #{keyword}, '%')
               OR category LIKE CONCAT('%', #{keyword}, '%')
               OR tags LIKE CONCAT('%', #{keyword}, '%'))
        ORDER BY recommend_score DESC
        LIMIT #{limit}
    """)
    List<Book> searchByKeyword(@Param("keyword") String keyword, @Param("limit") int limit);
}
