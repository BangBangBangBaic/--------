package com.learning.recommend.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.recommend.dto.PageResult;
import com.learning.recommend.dto.request.SearchRequest;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.entity.Blog;
import com.learning.recommend.entity.Book;
import com.learning.recommend.entity.UserFavorite;
import com.learning.recommend.entity.Website;
import com.learning.recommend.enums.DifficultyLevel;
import com.learning.recommend.exception.BusinessException;
import com.learning.recommend.mapper.BlogMapper;
import com.learning.recommend.mapper.BookMapper;
import com.learning.recommend.mapper.UserFavoriteMapper;
import com.learning.recommend.mapper.WebsiteMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 资源管理服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ResourceService {

    private final BookMapper bookMapper;
    private final WebsiteMapper websiteMapper;
    private final BlogMapper blogMapper;
    private final UserFavoriteMapper userFavoriteMapper;

    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取资源详情
     */
    public ResourceDetailResponse getResourceDetail(String type, Long id, Long userId) {
        return switch (type.toUpperCase()) {
            case "BOOK" -> convertBook(getBookById(id), userId);
            case "WEBSITE" -> convertWebsite(getWebsiteById(id), userId);
            case "BLOG" -> convertBlog(getBlogById(id), userId);
            default -> throw new BusinessException("未知资源类型: " + type);
        };
    }

    /**
     * 搜索资源（分页）
     */
    public PageResult<ResourceDetailResponse> searchResources(SearchRequest request, Long userId) {
        String type = request.getResourceType();
        
        // 如果指定了类型，只搜索对应类型
        if (StringUtils.hasText(type)) {
            return switch (type.toUpperCase()) {
                case "BOOK" -> searchBooks(request, userId);
                case "WEBSITE" -> searchWebsites(request, userId);
                case "BLOG" -> searchBlogs(request, userId);
                default -> throw new BusinessException("未知资源类型: " + type);
            };
        }

        // 未指定类型，综合搜索所有类型
        return searchAll(request, userId);
    }

    // ==================== 书籍 ====================

    public Book getBookById(Long id) {
        Book book = bookMapper.selectById(id);
        if (book == null) throw new BusinessException("书籍不存在");
        return book;
    }

    private PageResult<ResourceDetailResponse> searchBooks(SearchRequest request, Long userId) {
        Page<Book> page = new Page<>(request.getPage(), request.getSize());
        LambdaQueryWrapper<Book> wrapper = buildBookQuery(request);
        Page<Book> result = bookMapper.selectPage(page, wrapper);
        
        Set<Long> favoriteIds = getUserFavoriteIds(userId, "BOOK");
        List<ResourceDetailResponse> records = result.getRecords().stream()
                .map(b -> convertBook(b, favoriteIds))
                .collect(Collectors.toList());
        return PageResult.of(records, result.getTotal(), request.getPage(), request.getSize());
    }

    private LambdaQueryWrapper<Book> buildBookQuery(SearchRequest request) {
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(request.getKeyword())) {
            wrapper.and(w -> w
                .like(Book::getTitle, request.getKeyword())
                .or().like(Book::getAuthor, request.getKeyword())
                .or().like(Book::getDescription, request.getKeyword())
                .or().like(Book::getTags, request.getKeyword()));
        }
        if (StringUtils.hasText(request.getCategory())) {
            wrapper.eq(Book::getCategory, request.getCategory());
        }
        if (request.getDifficulty() != null) {
            wrapper.eq(Book::getDifficulty, request.getDifficulty());
        }
        applySorting(wrapper, request);
        return wrapper;
    }

    // ==================== 网站 ====================

    public Website getWebsiteById(Long id) {
        Website website = websiteMapper.selectById(id);
        if (website == null) throw new BusinessException("网站资源不存在");
        return website;
    }

    private PageResult<ResourceDetailResponse> searchWebsites(SearchRequest request, Long userId) {
        Page<Website> page = new Page<>(request.getPage(), request.getSize());
        LambdaQueryWrapper<Website> wrapper = buildWebsiteQuery(request);
        Page<Website> result = websiteMapper.selectPage(page, wrapper);
        
        Set<Long> favoriteIds = getUserFavoriteIds(userId, "WEBSITE");
        List<ResourceDetailResponse> records = result.getRecords().stream()
                .map(w -> convertWebsite(w, favoriteIds))
                .collect(Collectors.toList());
        return PageResult.of(records, result.getTotal(), request.getPage(), request.getSize());
    }

    private LambdaQueryWrapper<Website> buildWebsiteQuery(SearchRequest request) {
        LambdaQueryWrapper<Website> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(request.getKeyword())) {
            wrapper.and(w -> w
                .like(Website::getName, request.getKeyword())
                .or().like(Website::getDescription, request.getKeyword())
                .or().like(Website::getTags, request.getKeyword()));
        }
        if (StringUtils.hasText(request.getCategory())) {
            wrapper.eq(Website::getCategory, request.getCategory());
        }
        if (request.getDifficulty() != null) {
            wrapper.eq(Website::getDifficulty, request.getDifficulty());
        }
        return wrapper;
    }

    // ==================== 博客 ====================

    public Blog getBlogById(Long id) {
        Blog blog = blogMapper.selectById(id);
        if (blog == null) throw new BusinessException("博客资源不存在");
        return blog;
    }

    private PageResult<ResourceDetailResponse> searchBlogs(SearchRequest request, Long userId) {
        Page<Blog> page = new Page<>(request.getPage(), request.getSize());
        LambdaQueryWrapper<Blog> wrapper = buildBlogQuery(request);
        Page<Blog> result = blogMapper.selectPage(page, wrapper);
        
        Set<Long> favoriteIds = getUserFavoriteIds(userId, "BLOG");
        List<ResourceDetailResponse> records = result.getRecords().stream()
                .map(b -> convertBlog(b, favoriteIds))
                .collect(Collectors.toList());
        return PageResult.of(records, result.getTotal(), request.getPage(), request.getSize());
    }

    private LambdaQueryWrapper<Blog> buildBlogQuery(SearchRequest request) {
        LambdaQueryWrapper<Blog> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(request.getKeyword())) {
            wrapper.and(w -> w
                .like(Blog::getTitle, request.getKeyword())
                .or().like(Blog::getAuthor, request.getKeyword())
                .or().like(Blog::getDescription, request.getKeyword())
                .or().like(Blog::getTags, request.getKeyword()));
        }
        if (StringUtils.hasText(request.getCategory())) {
            wrapper.eq(Blog::getCategory, request.getCategory());
        }
        if (request.getDifficulty() != null) {
            wrapper.eq(Blog::getDifficulty, request.getDifficulty());
        }
        return wrapper;
    }

    // ==================== 综合搜索 ====================

    private PageResult<ResourceDetailResponse> searchAll(SearchRequest request, Long userId) {
        // 综合搜索：分别搜索三种类型，合并结果
        List<ResourceDetailResponse> allResults = new ArrayList<>();

        SearchRequest subReq = new SearchRequest();
        subReq.setKeyword(request.getKeyword());
        subReq.setCategory(request.getCategory());
        subReq.setDifficulty(request.getDifficulty());
        subReq.setPage(1);
        subReq.setSize(request.getSize());

        subReq.setResourceType("BOOK");
        PageResult<ResourceDetailResponse> books = searchBooks(subReq, userId);
        allResults.addAll(books.getRecords());

        subReq.setResourceType("WEBSITE");
        PageResult<ResourceDetailResponse> websites = searchWebsites(subReq, userId);
        allResults.addAll(websites.getRecords());

        subReq.setResourceType("BLOG");
        PageResult<ResourceDetailResponse> blogs = searchBlogs(subReq, userId);
        allResults.addAll(blogs.getRecords());

        // 按推荐分降序排序
        allResults.sort((a, b) -> {
            int scoreA = a.getRecommendScore() != null ? a.getRecommendScore() : 0;
            int scoreB = b.getRecommendScore() != null ? b.getRecommendScore() : 0;
            return scoreB - scoreA;
        });

        long total = books.getTotal() + websites.getTotal() + blogs.getTotal();
        int from = (request.getPage() - 1) * request.getSize();
        int to = Math.min(from + request.getSize(), allResults.size());
        List<ResourceDetailResponse> paged = (from < allResults.size())
                ? allResults.subList(from, to)
                : List.of();

        return PageResult.of(paged, total, request.getPage(), request.getSize());
    }

    // ==================== 转换工具 ====================

    public ResourceDetailResponse convertBook(Book book, Long userId) {
        Set<Long> ids = getUserFavoriteIds(userId, "BOOK");
        return convertBook(book, ids);
    }

    public ResourceDetailResponse convertBook(Book book, Set<Long> favoriteIds) {
        ResourceDetailResponse r = new ResourceDetailResponse();
        r.setId(book.getId());
        r.setType("BOOK");
        r.setTitle(book.getTitle());
        r.setAuthor(book.getAuthor());
        r.setIsbn(book.getIsbn());
        r.setCoverUrl(book.getCoverUrl());
        r.setDescription(book.getDescription());
        r.setCategory(book.getCategory());
        r.setDifficulty(book.getDifficulty());
        r.setDifficultyLabel(getDifficultyLabel(book.getDifficulty()));
        r.setRating(book.getRating());
        r.setRecommendScore(book.getRecommendScore());
        r.setTags(book.getTags());
        r.setCreatedAt(book.getCreatedAt() != null ? book.getCreatedAt().format(DTF) : null);
        r.setIsFavorited(favoriteIds != null && favoriteIds.contains(book.getId()));
        return r;
    }

    public ResourceDetailResponse convertWebsite(Website website, Long userId) {
        Set<Long> ids = getUserFavoriteIds(userId, "WEBSITE");
        return convertWebsite(website, ids);
    }

    public ResourceDetailResponse convertWebsite(Website website, Set<Long> favoriteIds) {
        ResourceDetailResponse r = new ResourceDetailResponse();
        r.setId(website.getId());
        r.setType("WEBSITE");
        r.setTitle(website.getName());
        r.setUrl(website.getUrl());
        r.setDescription(website.getDescription());
        r.setCategory(website.getCategory());
        r.setDifficulty(website.getDifficulty());
        r.setDifficultyLabel(getDifficultyLabel(website.getDifficulty()));
        r.setRating(website.getRating());
        r.setRecommendScore(website.getRecommendScore());
        r.setTags(website.getTags());
        r.setCreatedAt(website.getCreatedAt() != null ? website.getCreatedAt().format(DTF) : null);
        r.setIsFavorited(favoriteIds != null && favoriteIds.contains(website.getId()));
        return r;
    }

    public ResourceDetailResponse convertBlog(Blog blog, Long userId) {
        Set<Long> ids = getUserFavoriteIds(userId, "BLOG");
        return convertBlog(blog, ids);
    }

    public ResourceDetailResponse convertBlog(Blog blog, Set<Long> favoriteIds) {
        ResourceDetailResponse r = new ResourceDetailResponse();
        r.setId(blog.getId());
        r.setType("BLOG");
        r.setTitle(blog.getTitle());
        r.setAuthor(blog.getAuthor());
        r.setUrl(blog.getUrl());
        r.setPlatform(blog.getPlatform());
        r.setDescription(blog.getDescription());
        r.setCategory(blog.getCategory());
        r.setDifficulty(blog.getDifficulty());
        r.setDifficultyLabel(getDifficultyLabel(blog.getDifficulty()));
        r.setRating(blog.getRating());
        r.setRecommendScore(blog.getRecommendScore());
        r.setTags(blog.getTags());
        r.setCreatedAt(blog.getCreatedAt() != null ? blog.getCreatedAt().format(DTF) : null);
        r.setIsFavorited(favoriteIds != null && favoriteIds.contains(blog.getId()));
        return r;
    }

    private Set<Long> getUserFavoriteIds(Long userId, String resourceType) {
        if (userId == null) return Set.of();
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
               .eq(UserFavorite::getResourceType, resourceType)
               .select(UserFavorite::getResourceId);
        return userFavoriteMapper.selectList(wrapper).stream()
                .map(UserFavorite::getResourceId)
                .collect(Collectors.toSet());
    }

    private String getDifficultyLabel(Integer difficulty) {
        if (difficulty == null) return null;
        try {
            return DifficultyLevel.fromCode(difficulty).getLabel();
        } catch (IllegalArgumentException e) {
            return "未知";
        }
    }

    @SuppressWarnings("unchecked")
    private <T> void applySorting(LambdaQueryWrapper<T> wrapper, SearchRequest request) {
        // 默认按推荐分降序
        if ("rating".equals(request.getSortBy())) {
            wrapper.orderByDesc(true, e -> "rating");
        } else {
            wrapper.orderByDesc(true, e -> "recommend_score");
        }
    }
}
