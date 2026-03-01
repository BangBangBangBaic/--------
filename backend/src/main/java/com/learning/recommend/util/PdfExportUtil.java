package com.learning.recommend.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.OutputStream;
import java.util.List;

/**
 * PDF 导出工具类
 */
@Slf4j
public class PdfExportUtil {

    private PdfExportUtil() {}

    public static void exportToPdf(List<ResourceDetailResponse> resources,
                                    LearningPathResponse learningPath,
                                    OutputStream out) throws Exception {
        Document document = new Document(PageSize.A4, 50, 50, 50, 50);
        PdfWriter.getInstance(document, out);
        document.open();

        // 中文字体
        BaseFont bfChinese = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED);
        Font titleFont = new Font(bfChinese, 22, Font.BOLD, new BaseColor(51, 51, 51));
        Font headingFont = new Font(bfChinese, 16, Font.BOLD, new BaseColor(68, 68, 68));
        Font bodyFont = new Font(bfChinese, 11, Font.NORMAL, new BaseColor(80, 80, 80));
        Font boldFont = new Font(bfChinese, 11, Font.BOLD, new BaseColor(51, 51, 51));
        Font smallFont = new Font(bfChinese, 9, Font.NORMAL, BaseColor.GRAY);

        // 标题
        Paragraph title = new Paragraph("学习推荐报告", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20f);
        document.add(title);

        // 分割线
        document.add(new Paragraph(" "));

        // 学习路线章节
        if (learningPath != null) {
            Paragraph pathTitle = new Paragraph("一、学习路线: " + learningPath.getName(), headingFont);
            pathTitle.setSpacingBefore(10f);
            pathTitle.setSpacingAfter(10f);
            document.add(pathTitle);

            if (learningPath.getDescription() != null) {
                document.add(new Paragraph(learningPath.getDescription(), bodyFont));
            }

            if (learningPath.getSteps() != null) {
                for (LearningPathResponse.PathStep step : learningPath.getSteps()) {
                    Paragraph stepPara = new Paragraph(
                            "步骤 " + step.getOrder() + ": " + step.getTitle(), boldFont);
                    stepPara.setSpacingBefore(8f);
                    document.add(stepPara);

                    if (step.getResources() != null) {
                        for (ResourceDetailResponse res : step.getResources()) {
                            Paragraph resPara = new Paragraph("  • " + res.getTitle()
                                    + " (" + res.getType() + ")", bodyFont);
                            document.add(resPara);
                        }
                    }
                }
            }
            document.add(new Paragraph(" "));
        }

        // 推荐资源章节
        Paragraph resTitle = new Paragraph("二、推荐资源列表", headingFont);
        resTitle.setSpacingBefore(10f);
        resTitle.setSpacingAfter(10f);
        document.add(resTitle);

        if (resources != null && !resources.isEmpty()) {
            PdfPTable table = new PdfPTable(new float[]{1f, 3f, 1.5f, 1f, 1f});
            table.setWidthPercentage(100);
            table.setSpacingBefore(5f);

            // 表头
            String[] headers = {"序号", "名称", "类型", "难度", "评分"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, boldFont));
                cell.setBackgroundColor(new BaseColor(240, 240, 240));
                cell.setPadding(8);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            int index = 1;
            for (ResourceDetailResponse res : resources) {
                table.addCell(createCell(String.valueOf(index++), bodyFont));
                table.addCell(createCell(res.getTitle() != null ? res.getTitle() : "-", bodyFont));
                table.addCell(createCell(res.getType() != null ? res.getType() : "-", bodyFont));
                table.addCell(createCell(res.getDifficultyLabel() != null ? res.getDifficultyLabel() : "-", bodyFont));
                table.addCell(createCell(res.getRating() != null ? res.getRating().toString() : "-", bodyFont));
            }
            document.add(table);
        } else {
            document.add(new Paragraph("暂无推荐资源", bodyFont));
        }

        // 页脚
        document.add(new Paragraph(" "));
        Paragraph footer = new Paragraph("— 由学习推荐书籍平台自动生成 —", smallFont);
        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);

        document.close();
    }

    private static PdfPCell createCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(6);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        return cell;
    }
}
