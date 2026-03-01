package com.learning.recommend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.learning.recommend.entity.Website;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 网站资源 Mapper
 */
@Mapper
public interface WebsiteMapper extends BaseMapper<Website> {

    @Select("""
        SELECT * FROM t_website
        WHERE is_deleted = 0
          AND (name LIKE CONCAT('%', #{keyword}, '%')
               OR description LIKE CONCAT('%', #{keyword}, '%')
               OR category LIKE CONCAT('%', #{keyword}, '%')
               OR tags LIKE CONCAT('%', #{keyword}, '%'))
        ORDER BY recommend_score DESC
        LIMIT #{limit}
    """)
    List<Website> searchByKeyword(@Param("keyword") String keyword, @Param("limit") int limit);
}
