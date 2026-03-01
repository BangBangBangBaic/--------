package com.learning.recommend.service;

import com.learning.recommend.dto.request.ExportRequest;
import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import com.learning.recommend.util.PdfExportUtil;
import com.learning.recommend.util.WordExportUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * 导出服务（PDF/Word）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ExportService {

    private final ResourceService resourceService;
    private final LearningPathService learningPathService;

    /**
     * 导出 PDF
     */
    public byte[] exportPdf(ExportRequest request, Long userId) {
        List<ResourceDetailResponse> resources = collectResources(request, userId);
        LearningPathResponse learningPath = null;
        if (Boolean.TRUE.equals(request.getIncludeLearningPath()) && request.getLearningPathId() != null) {
            learningPath = learningPathService.getPathDetail(request.getLearningPathId(), userId);
        }

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PdfExportUtil.exportToPdf(resources, learningPath, out);
            log.info("PDF 导出完成: 资源数={}", resources.size());
            return out.toByteArray();
        } catch (Exception e) {
            log.error("PDF 导出失败", e);
            throw new RuntimeException("PDF 导出失败: " + e.getMessage());
        }
    }

    /**
     * 导出 Word
     */
    public byte[] exportWord(ExportRequest request, Long userId) {
        List<ResourceDetailResponse> resources = collectResources(request, userId);
        LearningPathResponse learningPath = null;
        if (Boolean.TRUE.equals(request.getIncludeLearningPath()) && request.getLearningPathId() != null) {
            learningPath = learningPathService.getPathDetail(request.getLearningPathId(), userId);
        }

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            WordExportUtil.exportToWord(resources, learningPath, out);
            log.info("Word 导出完成: 资源数={}", resources.size());
            return out.toByteArray();
        } catch (Exception e) {
            log.error("Word 导出失败", e);
            throw new RuntimeException("Word 导出失败: " + e.getMessage());
        }
    }

    private List<ResourceDetailResponse> collectResources(ExportRequest request, Long userId) {
        List<ResourceDetailResponse> resources = new ArrayList<>();
        List<String> types = request.getResourceTypes();
        
        for (int i = 0; i < request.getResourceIds().size(); i++) {
            Long resId = request.getResourceIds().get(i);
            String type = (types != null && i < types.size()) ? types.get(i) : "BOOK";
            try {
                resources.add(resourceService.getResourceDetail(type, resId, userId));
            } catch (Exception e) {
                log.warn("加载导出资源失败: type={}, id={}", type, resId, e);
            }
        }
        return resources;
    }
}
