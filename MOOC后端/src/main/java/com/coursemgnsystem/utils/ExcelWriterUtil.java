package com.coursemgnsystem.utils;

import cn.hutool.core.date.DateUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.coursemgnsystem.entity.course.CoursesVersion;

import java.nio.file.Path;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public class ExcelWriterUtil {

    /**
     * 使用 Hutool ExcelWriter 将课程版本信息写入 Excel 文件。
     *
     * @param info       课程版本信息对象
     * @param outputPath 输出文件路径（应为 .xlsx 文件）
     */
    public static void writeCourseAuditInfo(CoursesVersion info, Path outputPath) {
        // 创建 ExcelWriter（默认使用 xlsx 格式）
        ExcelWriter writer = ExcelUtil.getWriter(outputPath.toFile());

        // 写入表头
        List<String> headers = Arrays.asList(
                "课程名称", "课程编号", "课程版本号", "发布状态",
                "教学目标", "课程简介", "授课教师姓名", "先修课程",
                "参考资料", "是否已删除", "创建时间", "最近更新时间"
        );
        writer.writeRow(headers);

        // 写入内容
        List<Object> row = Arrays.asList(
                emptySafe(info.getCourseName()),
                emptySafe(info.getCourseCode()),
                info.getVersionNumber(),
                emptySafe(info.getPublishedStatus()),
                emptySafe(info.getLearningObjective()),
                emptySafe(info.getCourseOverview()),
                emptySafe(info.getTeacherName()),
                emptySafe(info.getPrerequisites()),
                emptySafe(info.getReferenceInfo()),
                info.getIsdeleted() != null && info.getIsdeleted() ? "是" : "否",
                formatTime(info.getCreateTime()),
                formatTime(info.getLastUpdated())
        );
        writer.writeRow(row);

        // 自动列宽，提升可读性
        writer.autoSizeColumnAll();

        // 关闭写入器，自动刷盘
        writer.close();
    }

    // 避免 null 写入 Excel，统一为空字符串
    private static String emptySafe(String input) {
        return input != null ? input : "";
    }

    // 格式化时间为 yyyy-MM-dd HH:mm:ss
    private static String formatTime(Timestamp ts) {
        return ts != null ? DateUtil.format(ts, "yyyy-MM-dd HH:mm:ss") : "";
    }
}
