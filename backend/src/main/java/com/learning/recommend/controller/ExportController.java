package com.learning.recommend.controller;

import com.learning.recommend.dto.request.ExportRequest;
import com.learning.recommend.service.ExportService;
import com.learning.recommend.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 导出接口
 */
@Tag(name = "导出模块", description = "PDF/Word 文档导出")
@RestController
@RequestMapping("/api/v1/export")
@RequiredArgsConstructor
public class ExportController {

    private final ExportService exportService;
    private final JwtUtil jwtUtil;

    @Operation(summary = "导出 PDF")
    @PostMapping("/pdf")
    public ResponseEntity<byte[]> exportPdf(
            @Valid @RequestBody ExportRequest request,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        byte[] data = exportService.exportPdf(request, userId);
        String filename = URLEncoder.encode("学习推荐报告.pdf", StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + filename)
                .contentType(MediaType.APPLICATION_PDF)
                .contentLength(data.length)
                .body(data);
    }

    @Operation(summary = "导出 Word")
    @PostMapping("/word")
    public ResponseEntity<byte[]> exportWord(
            @Valid @RequestBody ExportRequest request,
            HttpServletRequest httpRequest) {
        Long userId = extractUserId(httpRequest);
        byte[] data = exportService.exportWord(request, userId);
        String filename = URLEncoder.encode("学习推荐报告.docx", StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + filename)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))
                .contentLength(data.length)
                .body(data);
    }

    private Long extractUserId(HttpServletRequest request) {
        try {
            String token = jwtUtil.resolveToken(request);
            if (token != null && jwtUtil.validateToken(token)) {
                return jwtUtil.getUserIdFromToken(token);
            }
        } catch (Exception ignored) {}
        return null;
    }
}
