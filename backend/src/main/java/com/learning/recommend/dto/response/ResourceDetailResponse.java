package com.learning.recommend.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 资源详情响应（通用）
 */
@Data
public class ResourceDetailResponse {

    private Long id;
    private String type;        // BOOK / WEBSITE / BLOG
    private String title;       // 书名 / 网站名 / 博客标题
    private String author;      // 作者（书籍、博客有）
    private String url;         // 链接（网站、博客有）
    private String isbn;        // ISBN（书籍有）
    private String coverUrl;    // 封面图
    private String platform;    // 平台（博客有）
    private String description;
    private String category;
    private Integer difficulty;
    private String difficultyLabel;
    private BigDecimal rating;
    private Integer recommendScore;
    private List<String> tags;
    private String createdAt;
    private Boolean isFavorited; // 当前用户是否已收藏
}
