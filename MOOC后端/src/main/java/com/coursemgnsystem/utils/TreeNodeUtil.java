package com.coursemgnsystem.utils;

import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.dtos.coursewareRequest;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.entity.course.SubjectCategory;

import java.util.*;
import java.util.stream.Collectors;

//用于生成各种实体类的树构建
public class TreeNodeUtil {
    public static List<TreeNode<SubjectCategory>> buildSubjectCategoryTree(List<SubjectCategory> categories) {
        // 用于快速查找父子关系
        Map<Integer, TreeNode<SubjectCategory>> nodeMap = new HashMap<>();
        List<TreeNode<SubjectCategory>> rootNodes = new ArrayList<>();

        // 初始化所有节点
        for (SubjectCategory category : categories) {
            TreeNode<SubjectCategory> node = new TreeNode<>(
                    category.getSubjectCategoryId(),
                    category.getCategoryName(),
                    category
            );
            nodeMap.put(category.getSubjectCategoryId(), node);
        }

        // 构建树状结构
        for (SubjectCategory category : categories) {
            Integer parentId = category.getParentCategoryId();
            TreeNode<SubjectCategory> currentNode = nodeMap.get(category.getSubjectCategoryId());
            if (parentId == null) {
                // 没有父节点的为根节点
                rootNodes.add(currentNode);
            } else {
                // 有父节点，添加到父节点的子节点列表
                TreeNode<SubjectCategory> parentNode = nodeMap.get(parentId);
                if (parentNode != null) {
                    parentNode.addChild(currentNode);
                }
            }
        }

        return rootNodes;
    }

    public static List<TreeNode<coursewareRequest>> buildCoursewareRequestTree(
            List<Courseware> to_build_courseware,
            List<CourseSection> to_build_courseSection,
            Map<Integer, String> file_id_name_mapping) {
        // 用于快速查找 coursewareId -> Courseware
        Map<Integer, Courseware> coursewareMap = new HashMap<>();
        for (Courseware courseware : to_build_courseware) {
            coursewareMap.put(courseware.getId(), courseware);
        }

        // 用于快速查找 章节ID -> coursewareRequest 节点
        Map<Integer, TreeNode<coursewareRequest>> nodeMap = new HashMap<>();
        List<TreeNode<coursewareRequest>> rootNodes = new ArrayList<>();

        // 按 chapter_level 层级升序排列，确保先处理父节点
        to_build_courseSection.sort(Comparator
                .comparingInt(CourseSection::getChapterLevel1)
                .thenComparingInt(c -> c.getChapterLevel2() != null ? c.getChapterLevel2() : 0)
                .thenComparingInt(c -> c.getChapterLevel3() != null ? c.getChapterLevel3() : 0)
                .thenComparingInt(c -> c.getChapterLevel4() != null ? c.getChapterLevel4() : 0));







        int Id_increment = 1;
        Map<String, Integer> levelKeyToId = new HashMap<>();
        for (CourseSection section : to_build_courseSection) {
//            System.out.println(section.getCourseId());
//            System.out.println(section.getChapterLevel1());
//            System.out.println(section.getChapterLevel2());
//            System.out.println(section.getChapterLevel3());
//            System.out.println(section.getChapterLevel4());
//            System.out.println(section.isCourseware());
//            System.out.println(section.getTitle());
//            System.out.println(section.getAt_level());
            coursewareRequest request = new coursewareRequest();
            request.setIs_chapter(section.getAt_level() == 1); // 如果AT_LEVEL为1，必然是章
            request.setIs_courseware(section.isCourseware());
            request.setSection_head_str(buildSectionHeadStr(section));
            if(section.getAt_level() == 1){
                request.setSection_head_name("第" + request.getSection_head_str() + "章");
            }
            else{
                request.setSection_head_name("第" + request.getSection_head_str() + "节");
            }


            request.setChapter_id(section.getSection_id());

            if(!section.isCourseware()) {
                // 如果是章节，需要附带章节的标题
                request.setSection_title_name(section.getTitle());

            }
            if (section.isCourseware()) {
                // 如果是课件，需要附带课件的基本信息和ID
                Courseware courseware = coursewareMap.get(section.getCoursewareId());
                if (courseware != null) {
                    request.setSection_title_name(courseware.getTitle());
                    request.setCourseware_id(courseware.getId());
                    request.setBasic_info(courseware.getDescription());
                    request.setMaterial_type(courseware.getType());
                    request.setContent(courseware.getContent() != null ? courseware.getContent().toString() : null);
                    request.setFile_id(courseware.getFileId());
                    //System.out.println(String.format("在构建树的过程中得到fileId为:%s", courseware.getFileId()));
                    request.setFile_size(courseware.getFileSize() != null ? courseware.getFileSize().intValue() : null);
                    // file_name
                    request.setFile_name(file_id_name_mapping.get(courseware.getFileId()));
                }
            }

            TreeNode<coursewareRequest> node = new TreeNode<>();
            //设置节点数据和唯一ID
            node.setData(request);
            node.setId(Id_increment);
            nodeMap.put(Id_increment, node);

            levelKeyToId.put(buildSectionHeadStr(section), Id_increment);



            // 处理父子关系
            String parentKey = getParentKey(buildSectionHeadStr(section)); // 比如 "1-2"
            Integer parentId = levelKeyToId.get(parentKey); // 通过父层级字符串，找到父id

            if (parentId == null) {
                rootNodes.add(node); // 没有父节点就是根节点
            } else {
                TreeNode<coursewareRequest> parentNode = nodeMap.get(parentId);
                if (parentNode != null) {
                    parentNode.addChild(node);
                } else {
                    rootNodes.add(node); // 父节点还没建好，临时挂在根节点
                }
            }

            Id_increment++;
        }

        return rootNodes;
    }

    /**
     * 辅助方法：根据章节层级，生成节号字符串，比如 1-2-3
     */
    private static String buildSectionHeadStr(CourseSection section) {
        List<Integer> parts = new ArrayList<>();
        parts.add(section.getChapterLevel1());
        //System.out.println(parts);
        if(section.getAt_level() >= 2){
            parts.add(section.getChapterLevel2());
        }
        if(section.getAt_level() >= 3){
            parts.add(section.getChapterLevel3());
        }
        if(section.getAt_level() == 4){
            parts.add(section.getChapterLevel4());
        }
        //System.out.println(parts);
        return parts.stream().map(String::valueOf).collect(Collectors.joining("-"));
    }
    /**
     * 辅助方法：从当前章节字符串（比如 "1-2-3"）里，找出它的父章节字符串（比如 "1-2"）
     */
    private static String getParentKey(String sectionKey) {
        if (sectionKey == null || !sectionKey.contains("-")) {
            return null; // 顶层节点，比如"1"，没有父节点
        }
        int lastDashIndex = sectionKey.lastIndexOf("-");
        return sectionKey.substring(0, lastDashIndex);
    }


}

