package com.learning.recommend.service;

import com.learning.recommend.dto.request.RecommendRequest;
import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.dto.response.RecommendResponse;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.entity.Blog;
import com.learning.recommend.entity.Book;
import com.learning.recommend.entity.LearningPath;
import com.learning.recommend.entity.Website;
import com.learning.recommend.mapper.BlogMapper;
import com.learning.recommend.mapper.BookMapper;
import com.learning.recommend.mapper.LearningPathMapper;
import com.learning.recommend.mapper.WebsiteMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 推荐服务（基于关键词匹配 + 权重排序）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RecommendService {

    private final BookMapper bookMapper;
    private final WebsiteMapper websiteMapper;
    private final BlogMapper blogMapper;
    private final LearningPathMapper learningPathMapper;
    private final ResourceService resourceService;

    /**
     * 根据需求获取推荐资源
     */
    public RecommendResponse recommend(RecommendRequest request, Long userId) {
        String keyword = request.getKeyword();
        int limit = request.getLimit() != null ? request.getLimit() : 20;
        List<String> types = request.getResourceTypes();
        boolean allTypes = types == null || types.isEmpty();

        List<ResourceDetailResponse> allResources = new ArrayList<>();

        // 搜索各类型资源
        if (allTypes || types.contains("BOOK")) {
            List<Book> books = bookMapper.searchByKeyword(keyword, limit);
            books.stream()
                .filter(b -> matchFilters(b.getCategory(), b.getDifficulty(), request))
                .map(b -> resourceService.convertBook(b, userId))
                .forEach(allResources::add);
        }

        if (allTypes || types.contains("WEBSITE")) {
            List<Website> websites = websiteMapper.searchByKeyword(keyword, limit);
            websites.stream()
                .filter(w -> matchFilters(w.getCategory(), w.getDifficulty(), request))
                .map(w -> resourceService.convertWebsite(w, userId))
                .forEach(allResources::add);
        }

        if (allTypes || types.contains("BLOG")) {
            List<Blog> blogs = blogMapper.searchByKeyword(keyword, limit);
            blogs.stream()
                .filter(b -> matchFilters(b.getCategory(), b.getDifficulty(), request))
                .map(b -> resourceService.convertBlog(b, userId))
                .forEach(allResources::add);
        }

        // 按推荐分排序
        allResources.sort((a, b) -> {
            int scoreA = a.getRecommendScore() != null ? a.getRecommendScore() : 0;
            int scoreB = b.getRecommendScore() != null ? b.getRecommendScore() : 0;
            return scoreB - scoreA;
        });

        // 限制数量
        if (allResources.size() > limit) {
            allResources = allResources.subList(0, limit);
        }

        // 搜索匹配的学习路线
        LearningPathResponse learningPathResponse = null;
        List<LearningPath> paths = learningPathMapper.searchByKeyword(keyword, 1);
        if (!paths.isEmpty()) {
            learningPathResponse = convertLearningPath(paths.get(0), userId);
        }

        // 组装响应
        RecommendResponse response = new RecommendResponse();
        response.setResources(allResources);
        response.setTotal(allResources.size());
        response.setLearningPath(learningPathResponse);

        log.info("推荐查询完成: keyword={}, 结果数={}", keyword, allResources.size());
        return response;
    }

    /**
     * 转换学习路线实体为响应对象
     */
    @SuppressWarnings("unchecked")
    public LearningPathResponse convertLearningPath(LearningPath path, Long userId) {
        LearningPathResponse response = new LearningPathResponse();
        response.setId(path.getId());
        response.setName(path.getName());
        response.setDescription(path.getDescription());
        response.setCategory(path.getCategory());

        List<LearningPathResponse.PathStep> stepResponses = new ArrayList<>();
        if (path.getSteps() != null) {
            for (Map<String, Object> stepMap : path.getSteps()) {
                LearningPathResponse.PathStep step = new LearningPathResponse.PathStep();
                step.setOrder(stepMap.get("order") != null ? ((Number) stepMap.get("order")).intValue() : 0);
                step.setTitle((String) stepMap.get("title"));

                // 解析资源 ID 列表，查询关联资源
                List<ResourceDetailResponse> resources = new ArrayList<>();
                Object resourceIdsObj = stepMap.get("resourceIds");
                if (resourceIdsObj instanceof List<?> idList) {
                    for (Object idObj : idList) {
                        Long resId = ((Number) idObj).longValue();
                        try {
                            // 尝试按书籍查找
                            Book book = bookMapper.selectById(resId);
                            if (book != null) {
                                resources.add(resourceService.convertBook(book, userId));
                                continue;
                            }
                            Website website = websiteMapper.selectById(resId);
                            if (website != null) {
                                resources.add(resourceService.convertWebsite(website, userId));
                                continue;
                            }
                            Blog blog = blogMapper.selectById(resId);
                            if (blog != null) {
                                resources.add(resourceService.convertBlog(blog, userId));
                            }
                        } catch (Exception e) {
                            log.warn("解析学习路线资源失败: stepOrder={}, resourceId={}", step.getOrder(), resId, e);
                        }
                    }
                }
                step.setResources(resources);
                stepResponses.add(step);
            }
        }
        response.setSteps(stepResponses);
        return response;
    }

    private boolean matchFilters(String category, Integer difficulty, RecommendRequest request) {
        if (request.getCategory() != null && !request.getCategory().isEmpty()
                && !request.getCategory().equals(category)) {
            return false;
        }
        if (request.getDifficulty() != null && !request.getDifficulty().equals(difficulty)) {
            return false;
        }
        return true;
    }
}
