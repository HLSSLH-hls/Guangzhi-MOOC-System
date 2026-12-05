package com.coursemgnsystem.utils;
import com.coursemgnsystem.entity.course.CourseSection;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import java.io.*;
import java.util.*;
import java.util.regex.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.usermodel.XWPFStyle;
import org.apache.poi.xwpf.usermodel.XWPFStyles;

public class CourseImportUtil {

    public static class SectionNode {
        public String title;
        public int level;

        public List<SectionNode> getChildren() {
            return children;
        }

        public void setChildren(List<SectionNode> children) {
            this.children = children;
        }

        public int getLevel() {
            return level;
        }

        public void setLevel(int level) {
            this.level = level;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public List<SectionNode> children = new ArrayList<>();

        public SectionNode(String title, int level) {
            this.title = title;
            this.level = level;
        }
    }

    public static List<SectionNode> parseCatalogue(File file) throws IOException {
        String name = file.getName().toLowerCase();
        if (name.endsWith(".md")) {
            return parseMarkdown(file);
        } else if (name.endsWith(".pdf")) {
            return parsePdf(file);
        } else {
            throw new IllegalArgumentException("Unsupported file type: " + name);
        }
    }

    public static String sanitizeTitle(String rawTitle) {
        String cleaned = rawTitle.trim();

        // 删除如 "第Ⅳ章"、"第4节"
        cleaned = cleaned.replaceAll("^第[一二三四五六七八九十百千万1234567890ⅰⅱⅲⅳⅴⅵⅶⅷⅸⅹIVXLCDMivxlcdm]+[章节]\\s*", "");

        // 删除英文 Chapter/Section 前缀
        cleaned = cleaned.replaceAll("^(Chapter|Section|CHAPTER|SECTION)\\s*", "");

        // 删除混合编号开头，如：
        // - 1.2
        // - Ⅱ.3.4.v
        // - 16.ix
        // - 2.iv.iii
        // 支持大写罗马、小写罗马、阿拉伯数字混合，任意深度
        cleaned = cleaned.replaceAll("^([\\dⅰⅱⅲⅳⅴⅵⅶⅷⅸⅹIVXLCDMivxlcdm]+\\.)*[\\dⅰⅱⅲⅳⅴⅵⅶⅷⅸⅹIVXLCDMivxlcdm]+[\\s:：.-]*", "");

        // 剔除残留前缀符号
        cleaned = cleaned.replaceAll("^[\\s:：.-]+", "");

        return cleaned.trim();
    }



//
//    public static List<SectionNode> parseDocx(File file) throws IOException {
//        List<SectionNode> root = new ArrayList<>();
//        Deque<SectionNode> stack = new ArrayDeque<>();
//
//        try (FileInputStream fis = new FileInputStream(file);
//             XWPFDocument document = new XWPFDocument(fis)) {
//
//            XWPFStyles styles = document.getStyles();
//
//            for (XWPFParagraph para : document.getParagraphs()) {
//                String text = para.getText().trim();
//                if (text.isEmpty()) continue;
//
//                String styleId = para.getStyle();
//                System.out.println("段落内容: \"" + text + "\"");
//                System.out.println("样式ID: " + styleId);
//
//                int level = getHeadingLevel(para, styles);
//                System.out.println("识别到的层级: " + level);
//
//                if (level >= 1 && level <= 4) {
//                    SectionNode node = new SectionNode(text, level);
//                    while (!stack.isEmpty() && stack.peek().level >= level) stack.pop();
//                    if (stack.isEmpty()) {
//                        root.add(node);
//                    } else {
//                        stack.peek().children.add(node);
//                    }
//                    stack.push(node);
//                }
//            }
//        }
//        return root;
//    }
//
//    private static int getHeadingLevel(XWPFParagraph para, XWPFStyles styles) {
//        String styleId = para.getStyle();
//        if (styleId == null || styles == null) return -1;
//
//        XWPFStyle style = styles.getStyle(styleId);
//        if (style == null || style.getCTStyle() == null) return -1;
//
//        // 打印样式名和优先级
//        String styleName = style.getCTStyle().getName() != null ? style.getCTStyle().getName().getVal() : "null";
//        Integer priority = style.getCTStyle().getUiPriority() != null ? style.getCTStyle().getUiPriority().getVal().intValue() : null;
//
//        System.out.println("样式名称: " + styleName);
//        System.out.println("优先级: " + priority);
//
//        if (priority != null) return priority;
//
//        if (styleName != null && styleName.matches("(?i)(Heading|标题)\\s*(\\d+)")) {
//            return Integer.parseInt(styleName.replaceAll("\\D+", ""));
//        }
//
//        return -1;
//    }


    public static List<SectionNode> parseMarkdown(File file) throws IOException {
        List<SectionNode> root = new ArrayList<>();
        Deque<SectionNode> stack = new ArrayDeque<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.startsWith("#")) continue;

                int level = 0;
                while (level < line.length() && line.charAt(level) == '#') level++;
                if (level > 4) continue;

                String title = line.substring(level).trim();
                SectionNode node = new SectionNode(title, level);
                while (!stack.isEmpty() && stack.peek().level >= level) stack.pop();
                if (stack.isEmpty()) {
                    root.add(node);
                } else {
                    stack.peek().children.add(node);
                }
                stack.push(node);
            }
        }
        return root;
    }

    public static List<SectionNode> parsePdf(File file) throws IOException {
        List<SectionNode> root = new ArrayList<>();

        try (PDDocument document = Loader.loadPDF(file)) {
            PDDocumentOutline outline = document.getDocumentCatalog().getDocumentOutline();
            if (outline == null) {
                throw new IOException("PDF中未找到目录（Outline），请确认PDF具有内嵌目录结构。");
            }

            PDOutlineItem current = outline.getFirstChild();
            while (current != null) {
                SectionNode node = parseOutlineItem(current, 1);
                root.add(node);
                current = current.getNextSibling();
            }
        }
        return root;
    }

    private static SectionNode parseOutlineItem(PDOutlineItem item, int level) {
        String rawTitle = item.getTitle();
        String cleanTitle = sanitizeTitle(rawTitle);  // 清洗标题

        SectionNode node = new SectionNode(cleanTitle, level);
        PDOutlineItem child = item.getFirstChild();
        while (child != null) {
            node.children.add(parseOutlineItem(child, level + 1));
            child = child.getNextSibling();
        }
        return node;
    }

    public static List<CourseSection> flattenSections(List<SectionNode> sectionNodes, int courseVersionId) {
        List<CourseSection> result = new ArrayList<>();
        int[] levelCounters = new int[4]; // 从0开始代表1~4级计数器
        traverse(sectionNodes, 1, levelCounters, result, new int[4], courseVersionId);
        return result;
    }

    public static void traverse(List<SectionNode> nodes, int level, int[] counters, List<CourseSection> output, int[] parentLevels, int courseId) {
        for (SectionNode node : nodes) {
            if (level > 4) continue; // 限制最多4级
            counters[level - 1]++;   // 当前层编号 +1
            for (int i = level; i < 4; i++) counters[i] = 0; // 重置更深层编号

            CourseSection cs = new CourseSection();
            cs.setCourseId(courseId);
            cs.setAt_level(level);
            cs.setCourseware(false); // 初始默认非课件节点
            cs.setTitle(node.getTitle());
            cs.setCoursewareId(0);

            cs.setChapterLevel1(counters[0]);
            cs.setChapterLevel2(level >= 2 ? counters[1] : null);
            cs.setChapterLevel3(level >= 3 ? counters[2] : null);
            cs.setChapterLevel4(level >= 4 ? counters[3] : null);

            output.add(cs);

            if (!node.getChildren().isEmpty()) {
                traverse(node.getChildren(), level + 1, counters, output, counters.clone(), courseId);
            }
        }
    }

}
