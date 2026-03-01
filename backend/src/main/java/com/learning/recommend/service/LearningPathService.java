package com.learning.recommend.service;

import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.entity.LearningPath;
import com.learning.recommend.exception.BusinessException;
import com.learning.recommend.mapper.LearningPathMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 学习路线服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class LearningPathService {

    private final LearningPathMapper learningPathMapper;
    private final RecommendService recommendService;

    /**
     * 获取学习路线详情
     */
    public LearningPathResponse getPathDetail(Long pathId, Long userId) {
        LearningPath path = learningPathMapper.selectById(pathId);
        if (path == null) {
            throw new BusinessException("学习路线不存在");
        }
        return recommendService.convertLearningPath(path, userId);
    }
}
