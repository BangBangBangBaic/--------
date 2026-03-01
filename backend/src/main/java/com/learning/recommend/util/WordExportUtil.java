package com.learning.recommend.util;

import com.learning.recommend.dto.response.LearningPathResponse;
import com.learning.recommend.dto.response.ResourceDetailResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.*;

import java.io.OutputStream;
import java.util.List;

/**
 * Word 导出工具类
 */
@Slf4j
public class WordExportUtil {

    private WordExportUtil() {}

    public static void exportToWord(List<ResourceDetailResponse> resources,
                                     LearningPathResponse learningPath,
                                     OutputStream out) throws Exception {
        try (XWPFDocument document = new XWPFDocument()) {

            // 标题
            XWPFParagraph titlePara = document.createParagraph();
            titlePara.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun titleRun = titlePara.createRun();
            titleRun.setText("学习推荐报告");
            titleRun.setBold(true);
            titleRun.setFontSize(22);
            titleRun.setFontFamily("微软雅黑");
            titleRun.addBreak();

            // 学习路线
            if (learningPath != null) {
                addHeading(document, "一、学习路线: " + learningPath.getName());

                if (learningPath.getDescription() != null) {
                    addBodyText(document, learningPath.getDescription());
                }

                if (learningPath.getSteps() != null) {
                    for (LearningPathResponse.PathStep step : learningPath.getSteps()) {
                        addBodyText(document, "步骤 " + step.getOrder() + ": " + step.getTitle());
                        if (step.getResources() != null) {
                            for (ResourceDetailResponse res : step.getResources()) {
                                addBodyText(document, "  • " + res.getTitle() + " (" + res.getType() + ")");
                            }
                        }
                    }
                }
                document.createParagraph(); // 空行
            }

            // 推荐资源表格
            addHeading(document, "二、推荐资源列表");

            if (resources != null && !resources.isEmpty()) {
                XWPFTable table = document.createTable(resources.size() + 1, 5);
                table.setWidth("100%");

                // 表头
                setTableCell(table, 0, 0, "序号", true);
                setTableCell(table, 0, 1, "名称", true);
                setTableCell(table, 0, 2, "类型", true);
                setTableCell(table, 0, 3, "难度", true);
                setTableCell(table, 0, 4, "评分", true);

                // 数据行
                for (int i = 0; i < resources.size(); i++) {
                    ResourceDetailResponse res = resources.get(i);
                    setTableCell(table, i + 1, 0, String.valueOf(i + 1), false);
                    setTableCell(table, i + 1, 1, res.getTitle() != null ? res.getTitle() : "-", false);
                    setTableCell(table, i + 1, 2, res.getType() != null ? res.getType() : "-", false);
                    setTableCell(table, i + 1, 3, res.getDifficultyLabel() != null ? res.getDifficultyLabel() : "-", false);
                    setTableCell(table, i + 1, 4, res.getRating() != null ? res.getRating().toString() : "-", false);
                }
            } else {
                addBodyText(document, "暂无推荐资源");
            }

            // 页脚
            document.createParagraph();
            XWPFParagraph footerPara = document.createParagraph();
            footerPara.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun footerRun = footerPara.createRun();
            footerRun.setText("— 由学习推荐书籍平台自动生成 —");
            footerRun.setFontSize(9);
            footerRun.setColor("999999");
            footerRun.setFontFamily("微软雅黑");

            document.write(out);
        }
    }

    private static void addHeading(XWPFDocument doc, String text) {
        XWPFParagraph para = doc.createParagraph();
        XWPFRun run = para.createRun();
        run.setText(text);
        run.setBold(true);
        run.setFontSize(16);
        run.setFontFamily("微软雅黑");
    }

    private static void addBodyText(XWPFDocument doc, String text) {
        XWPFParagraph para = doc.createParagraph();
        XWPFRun run = para.createRun();
        run.setText(text);
        run.setFontSize(11);
        run.setFontFamily("微软雅黑");
    }

    private static void setTableCell(XWPFTable table, int row, int col, String text, boolean bold) {
        XWPFTableCell cell = table.getRow(row).getCell(col);
        cell.removeParagraph(0);
        XWPFParagraph para = cell.addParagraph();
        para.setAlignment(ParagraphAlignment.CENTER);
        XWPFRun run = para.createRun();
        run.setText(text);
        run.setFontSize(10);
        run.setBold(bold);
        run.setFontFamily("微软雅黑");
    }
}
