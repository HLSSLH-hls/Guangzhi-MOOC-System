package com.coursemgnsystem.service;

import cn.hutool.core.util.ZipUtil;
import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.controller.CourseSectionController;
import com.coursemgnsystem.dtos.coursewareRequest;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.CoursesVersion;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.utils.CourseImportUtil;
import com.coursemgnsystem.utils.ExcelWriterUtil;
import com.coursemgnsystem.utils.ZipUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class CourseExportService {

    @Resource
    private CourseSectionService courseSectionService;

    @Resource
    private CoursesVersionService coursesVersionService;

    @Resource
    private FileService fileService;

    public File exportCourseAsZip(Integer courseVersionId, Integer include_excel) throws IOException {

        //根目录
        Path tempDir = Files.createTempDirectory("course_export_");

        if(include_excel == 1){
            //课程信息
            CoursesVersion courseVersionInfo = coursesVersionService.selectById(courseVersionId);

            Path excelPath = tempDir.resolve("课程信息及审计信息.xlsx");
            ExcelWriterUtil.writeCourseAuditInfo(courseVersionInfo, excelPath);
        }



        Path readmePath = tempDir.resolve("README.txt");
        Files.writeString(readmePath, generateReadmeText());

        List<TreeNode<coursewareRequest>> chapterTree = courseSectionService.buildCourseSectionTree(courseVersionId);
        for (TreeNode<coursewareRequest> node : chapterTree) {
            processChapterNode(tempDir, node);
        }

        Path zipPath = Files.createTempFile("course_package_", ".zip");


        ZipUtils.zipDirectory(tempDir, zipPath);

        return zipPath.toFile();
    }

    //处理章节节点的数据
    private void processChapterNode(Path rootDir, TreeNode<coursewareRequest> node) throws IOException {
        Path chapterDir = rootDir.resolve(
                sanitizeFilename(node.getData().getSection_head_name()) + "_" +
                        sanitizeFilename(node.getData().getSection_title_name())
        );



        Files.createDirectories(chapterDir);

        //如果是章节的话(即这一条不是课件的话）,新增章节
        if (!node.getData().isIs_courseware()) {
            Path descFile = chapterDir.resolve("章节简介.txt");
            Files.writeString(descFile, node.getData().getBasic_info()!=null?node.getData().getBasic_info():"");
        }

        //如果有子章节且节点是课件的话，新增json
        List<Map<String, String>> jsonItems = new ArrayList<>();

        int order = 0;
        for (TreeNode<coursewareRequest> child : node.getChildren()) {

            if (Boolean.TRUE.equals(child.getData().isIs_courseware())) {
                Map<String, String> item = new LinkedHashMap<>();
                item.put("title", sanitizeFilename(child.getData().getSection_title_name()));
                item.put("type", child.getData().getMaterial_type());
                item.put("description", child.getData().getBasic_info());
                item.put("order", String.valueOf(order)); // 添加顺序字段
                //文件名需要加前缀，比如（视频）blabla
                String prefix = sanitizeFilename(child.getData().getSection_head_name()) + "_(" +
                        sanitizeFilename(child.getData().getMaterial_type()) + ")";
//如果是富文本，存html

                if ("RichText".equals(child.getData().getMaterial_type())) {
                    String safeName = sanitizeFilename(child.getData().getSection_title_name());
                    Path htmlPath = chapterDir.resolve(prefix + safeName + ".html");

                    Files.writeString(htmlPath, child.getData().getContent());
                    item.put("fileName", htmlPath.getFileName().toString());
                } else {
                    String fileName = prefix + child.getData().getFile_name();
                    //如果当前文件id不为null,找到对应的文件，放置到压缩包中
                    if (child.getData().getFile_id() != null) {
                        com.coursemgnsystem.entity.filesystem.Files file = fileService.getFileInfo(child.getData().getFile_id());
                        if (file != null) {
                            // 获取当前项目的根路径
                            String projectRoot = System.getProperty("user.dir");

                            // 拼接相对路径为绝对路径
                            Path absoluteFilePath = Paths.get(projectRoot, file.getFilePath());

                            // 防御性判断：文件是否存在
                            if (!Files.exists(absoluteFilePath)) {
                                throw new FileNotFoundException("文件未找到: " + absoluteFilePath.toString());
                            }

                            // 构建压缩包内的目标路径
                            String fileName2 = prefix + sanitizeFilename(child.getData().getFile_name());
                            Path filePath = chapterDir.resolve(fileName2);

                            // 拷贝文件
                            Files.copy(absoluteFilePath, filePath, StandardCopyOption.REPLACE_EXISTING);

                            // 记录元数据
                            item.put("fileName", fileName);
                        }
                    }

                }

                jsonItems.add(item);
                order++;
            }
        }

        Path jsonPath = chapterDir.resolve("coursewares.json");
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(jsonPath.toFile(), jsonItems);

        for (TreeNode<coursewareRequest> child : node.getChildren()) {
            //如果不是课件（即到叶子节点），则继续递归处理
            if (!Boolean.TRUE.equals(child.getData().isIs_courseware())) {
                processChapterNode(chapterDir, child);
            }
        }
    }

    public static String sanitizeFilename(String input) {
        if (input == null) return "null";
        // 替换所有非法字符为 _
        return input.replaceAll("[\\\\/:*?\"<>|]", "_");
    }


    public void importCourseStructureFromCatalogueFile(File to_extract_file, Integer courseVersionId) throws IOException {

       // System.out.println("输入的courseVersionId:"+courseVersionId);
        //[判断类型并调用解析库][输出 List<SectionNode> 结构（树）]（验证未通过直接返回错误）
        List<CourseImportUtil.SectionNode> sectionNodeList= CourseImportUtil.parseCatalogue(to_extract_file);
//
//        for(CourseImportUtil.SectionNode sectionNode : sectionNodeList){
//            System.out.println(sectionNode.getTitle());
//        }

        //[调用 flattenSections → List<CourseSection>]
        List<CourseSection> parsedResult = CourseImportUtil.flattenSections(sectionNodeList, courseVersionId);

//        for(CourseSection ps: parsedResult){
//            System.out.println(ps.getTitle());
//        }
        //[删除旧章节 → 插入新章节（已有函数）]
        List<TreeNode<coursewareRequest>> built_courses = courseSectionService.buildCourseSectionTree(courseVersionId);

        //删除旧章节
        for(TreeNode<coursewareRequest> treeNode: built_courses){
            //对于一级节点，一个个的删过去
            if(treeNode.getData().isIs_chapter()){

                coursewareRequest cr = treeNode.getData();
                //调用课程章节controller层的删除函数，删除相关章节和里面可能的课件和文件
                courseSectionService.DeleteFunction(cr, courseVersionId, true);
            }
        }
       // System.out.println("插入新章节结构");
        //插入新章节
        for(CourseSection to_insert_section: parsedResult){
            courseSectionService.addCourseSection(to_insert_section);
        }


    }



//
//    public void importCourseFromZip(File zipFile, Integer courseVersionId) throws IOException {
//        Path tempDir = Files.createTempDirectory("course_import_");
//        ZipUtils.unzip(zipFile.toPath(), tempDir);
//
//        // 读取结构
//        List<Path> chapterDirs = Files.walk(tempDir)
//                .filter(Files::isDirectory)
//                .filter(p -> !p.equals(tempDir))
//                .sorted()
//                .collect(Collectors.toList());
//
//        List<CourseSection> newSections = new ArrayList<>();
//        List<Courseware> newCoursewares = new ArrayList<>();
//
//        for (Path chapterDir : chapterDirs) {
//            Path descFile = chapterDir.resolve("章节简介.txt");
//            String sectionTitle = Files.exists(descFile) ? Files.readString(descFile) : chapterDir.getFileName().toString();
//
//            Path jsonPath = chapterDir.resolve("coursewares.json");
//            if (!Files.exists(jsonPath)) continue;
//
//            List<Map<String, String>> items = new ObjectMapper().readValue(jsonPath.toFile(), List.class);
//            for (Map<String, String> item : items) {
//                String title = item.get("title");
//                String type = item.get("type");
//                String description = item.get("description");
//                String fileName = item.get("fileName");
//
//                Courseware cw = new Courseware();
//                cw.setTitle(title);
//                cw.setType(type);
//                cw.setDescription(description);
//
//                Path filePath = chapterDir.resolve(fileName);
//                if ("RICH_TEXT".equals(type)) {
//                    cw.setContent(Files.readString(filePath));
//                } else {
//                    Integer fileId = fileService.storeFile(filePath.toFile());
//                    cw.setFileId(fileId);
//                }
//
//                newCoursewares.add(cw);
//            }
//
//            CourseSection section = new CourseSection();
//            section.setTitle(sectionTitle);
//            section.setCourseId(courseVersionId);
//            newSections.add(section);
//        }
//
//        // 清除原有章节与课件
//        coursewareIndexMapper.deleteByCourseVersion(courseVersionId);
//        coursewareMapper.deleteByCourseVersion(courseVersionId);
//
//        for (Courseware cw : newCoursewares) {
//            coursewareMapper.insert(cw);
//        }
//        for (CourseSection section : newSections) {
//            coursewareIndexMapper.insert(section);
//        }
//    }

    private String generateReadmeText() {
        return "该压缩包包含课程基本信息（Excel）、章节结构目录、课件及其描述信息。\n"
                + "导入时，请确保目录结构未被破坏，章节简介为 txt 格式，课件说明为 coursewares.json，导入课程时courseware.json是识别的依据，请遵守其规则。\n"
                + "关于coursewares.json,规则如下:(1)order字段用于记录课程顺序\n"
                + "富文本课件存为 .html，其余课件文件名前缀请勿修改（例如：(视频)课件名.mp4）。";
    }
}
