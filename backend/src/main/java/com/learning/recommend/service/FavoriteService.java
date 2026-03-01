package com.learning.recommend.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learning.recommend.dto.PageResult;
import com.learning.recommend.dto.request.FavoriteRequest;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.entity.UserFavorite;
import com.learning.recommend.exception.BusinessException;
import com.learning.recommend.mapper.UserFavoriteMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 收藏服务
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final UserFavoriteMapper userFavoriteMapper;
    private final ResourceService resourceService;

    /**
     * 添加收藏
     */
    public void addFavorite(Long userId, FavoriteRequest request) {
        // 检查是否已收藏
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
               .eq(UserFavorite::getResourceId, request.getResourceId())
               .eq(UserFavorite::getResourceType, request.getResourceType());
        if (userFavoriteMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("已收藏该资源");
        }

        UserFavorite favorite = new UserFavorite();
        favorite.setUserId(userId);
        favorite.setResourceId(request.getResourceId());
        favorite.setResourceType(request.getResourceType());
        userFavoriteMapper.insert(favorite);

        log.info("用户 {} 收藏资源: type={}, id={}", userId, request.getResourceType(), request.getResourceId());
    }

    /**
     * 取消收藏
     */
    public void removeFavorite(Long userId, Long favoriteId) {
        UserFavorite favorite = userFavoriteMapper.selectById(favoriteId);
        if (favorite == null || !favorite.getUserId().equals(userId)) {
            throw new BusinessException("收藏记录不存在");
        }
        userFavoriteMapper.deleteById(favoriteId);
        log.info("用户 {} 取消收藏: favoriteId={}", userId, favoriteId);
    }

    /**
     * 收藏列表（分页）
     */
    public PageResult<ResourceDetailResponse> listFavorites(Long userId, int page, int size) {
        Page<UserFavorite> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<UserFavorite> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFavorite::getUserId, userId)
               .orderByDesc(UserFavorite::getCreatedAt);
        Page<UserFavorite> result = userFavoriteMapper.selectPage(pageParam, wrapper);

        List<ResourceDetailResponse> records = new ArrayList<>();
        for (UserFavorite fav : result.getRecords()) {
            try {
                ResourceDetailResponse detail = resourceService.getResourceDetail(
                        fav.getResourceType(), fav.getResourceId(), userId);
                records.add(detail);
            } catch (Exception e) {
                log.warn("加载收藏资源失败: type={}, id={}", fav.getResourceType(), fav.getResourceId(), e);
            }
        }

        return PageResult.of(records, result.getTotal(), page, size);
    }
}
