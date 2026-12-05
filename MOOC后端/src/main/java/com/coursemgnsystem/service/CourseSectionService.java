package com.coursemgnsystem.service;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.dao.CourseSectionDao;
import com.coursemgnsystem.dao.CoursewareDao;
import com.coursemgnsystem.dao.FileDao;
import com.coursemgnsystem.dtos.coursewareRequest;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.entity.filesystem.Files;
import com.coursemgnsystem.utils.TreeNodeUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CourseSectionService {

    @Resource
    private CourseSectionDao courseSectionDao;

    @Resource
    private CoursewareDao coursewareDao;

    @Resource
    private FileDao fileDao;
    @Resource
    private FileService fileService;
    @Resource
    private CoursewareService coursewareService;

    // 获取所有课件章节
    public List<CourseSection> getAllCourseSections() {
        return courseSectionDao.selectAll();
    }

    // 根据课程ID获取相关的课件章节
    public List<CourseSection> getCourseSectionById(int id) {
        return courseSectionDao.selectByCourseVersionId(id);
    }

    //根据课程ID获取相关的课件
    public List<Courseware> getCoursewareListFromCourseSection(int versionId) {
        List<CourseSection> sections = courseSectionDao.selectByCourseVersionId(versionId);
        List<Integer> coursewareIds = sections.stream()
                .filter(CourseSection::isCourseware)
                .map(CourseSection::getCoursewareId)
                .distinct()
                .collect(Collectors.toList());

        if (coursewareIds.isEmpty()) {
            return Collections.emptyList();
        }

        return coursewareDao.selectByIds(coursewareIds);
    }

    //根据相关课件的文件ID获取相关的文件名
    public Map<Integer, String> getFileNamesByFileIds(List<Integer> fileIds) {
        if (fileIds == null || fileIds.isEmpty()) {
            return Collections.emptyMap();
        }
        List<Files> files = fileDao.selectByFileIds(fileIds);
        return files.stream()
                .collect(Collectors.toMap(Files::getFileId, Files::getFileName));
    }

    //根据相关课程的课件列表提取相关的文件ID
    public List<Integer> getFileIdsByCoursewareList(List<Courseware> coursewares) {
        List<Integer> fileIds = coursewares.stream()
                .map(Courseware::getFileId)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        return fileIds;
    }

    // 添加新的课件章节
    // 同时更新所有受其影响的chapterLevel的顺序数值
    public void addCourseSection(CourseSection courseSection) {

        int courseVersionId = courseSection.getCourseId();
        int pos = 0;
        Integer level1 = null, level2 = null, level3 = null, level4 = null;

        if (courseSection.getChapterLevel4() != null) {
            pos = 4;
            courseSection.setAt_level(4);
            level4 = courseSection.getChapterLevel4();
            level3 = courseSection.getChapterLevel3();
            level2 = courseSection.getChapterLevel2();
            level1 = courseSection.getChapterLevel1();
        } else {
            if (courseSection.getChapterLevel3() != null) {
                pos = 3;
                courseSection.setAt_level(3);
                level3 = courseSection.getChapterLevel3();
                level2 = courseSection.getChapterLevel2();
                level1 = courseSection.getChapterLevel1();
            } else {
                if (courseSection.getChapterLevel2() != null) {
                    pos = 2;
                    courseSection.setAt_level(2);
                    level2 = courseSection.getChapterLevel2();
                    level1 = courseSection.getChapterLevel1();
                } else {
                    pos = 1;
                    courseSection.setAt_level(1);
                    level1 = courseSection.getChapterLevel1();

                }
            }
        }
        courseSectionDao.updateChapterLevelsForAdd(courseVersionId, pos, level1, level2, level3, level4);
//        System.out.println(level1);
//        System.out.println(level2);
//        System.out.println(level3);
//        System.out.println(level4);


        //最后在空出来的位置中插入courseSection
        courseSectionDao.insert(courseSection);

    }

    // 更新现有的课件章节
    public void updateCourseSection(CourseSection courseSection) {
        courseSectionDao.updateByCourseSectionMapSelective(courseSection);

    }


    // 根据ID删除课件章节
    public void deleteCourseSection(CourseSection courseSection, boolean deleteAll) {

        //先删除这个节点及其子节点

        int courseVersionId = courseSection.getCourseId();
        int pos = 0;
        Integer level1 = null, level2 = null, level3 = null, level4 = null;
        //如果删除章节所有节点，则deleteALL转为true
        if(deleteAll) {
            courseSectionDao.deleteChapterAndChildren(courseVersionId, pos, level1, level2, level3, level4);
            return;
        }

        if (courseSection.getChapterLevel4() != null) {
            pos = 4;
            courseSection.setAt_level(4);
            level4 = courseSection.getChapterLevel4();
            level3 = courseSection.getChapterLevel3();
            level2 = courseSection.getChapterLevel2();
            level1 = courseSection.getChapterLevel1();

        } else {
            if (courseSection.getChapterLevel3() != null) {
                pos = 3;
                courseSection.setAt_level(3);
                level3 = courseSection.getChapterLevel3();
                level2 = courseSection.getChapterLevel2();
                level1 = courseSection.getChapterLevel1();

            } else {
                if (courseSection.getChapterLevel2() != null) {
                    pos = 2;
                    courseSection.setAt_level(2);
                    level2 = courseSection.getChapterLevel2();
                    level1 = courseSection.getChapterLevel1();
                } else {
                    pos = 1;
                    courseSection.setAt_level(1);
                    level1 = courseSection.getChapterLevel1();

                }
            }
        }

        courseSectionDao.deleteChapterAndChildren(courseVersionId, pos, level1, level2, level3, level4);
        //更新在这个节点之后的兄弟节点及兄弟节点的子节点们
        courseSectionDao.updateChapterLevelsForDelete(courseVersionId, pos, level1, level2, level3, level4);


    }

    public List<CourseSection> findDescendantSectionsWithCourseware(String head_str, int course_verison_id) {
        // 设置章节级别
        String[] levels = head_str.split("-");
        Integer level1 = null, level2 = null, level3 = null;
        Integer pos = 0;

//        System.out.println("传到DescendantSectionsWithCourseware的headstr是");
//        System.out.println(head_str);

        if (levels.length > 0) {
            level1 = Integer.parseInt(levels[0]);
            pos = 2;
        }
        if (levels.length > 1) {
            level2 = Integer.parseInt(levels[1]);
            pos = 3;
        }
        if (levels.length > 2) {
            level3 = Integer.parseInt(levels[2]);
            pos = 4;
        }


//        System.out.println(levels.length);
//        System.out.println(pos);


        return courseSectionDao.selectChildrenNodes(course_verison_id, pos, level1, level2, level3);
    }

    // 根据课程ID构建课件目录树
    public List<TreeNode<coursewareRequest>> buildCourseSectionTree(int versionId) {

        List<Courseware> to_build_courseware = getCoursewareListFromCourseSection(versionId);
//        for(Courseware courseware : to_build_courseware){
//            System.out.println(String.format("在构建树的过程中得到课件string为:%s", courseware.toString()));
//        }
        List<CourseSection> to_build_courseSection = getCourseSectionById(versionId);
        Map<Integer, String> file_id_name_mapping = getFileNamesByFileIds(getFileIdsByCoursewareList(to_build_courseware));
        // 使用TreeNodeUtil工具类来构建树结构
        return TreeNodeUtil.buildCoursewareRequestTree(
                to_build_courseware, to_build_courseSection, file_id_name_mapping
        );
    }


    public Result DeleteFunction(coursewareRequest comingRequest, int id, boolean deleteAll) {
        //如果这个章节节点携带课件，直接删除该课件及对应的文件即可（因为课件是在最底层，所以不用考虑其他课件）
        if(comingRequest.isIs_courseware()){
            coursewareService.deleteCourseware(comingRequest.getCourseware_id());
            fileService.deleteFile(comingRequest.getFile_id());
        }
        //如果是非携带课件的章节节点，首先查找出所有的该章节节点以下的，courseware_id不为null及不为0的节点，然后搜出这些课件，删除它们。
        else{
            //System.out.println("开始删除非携带课件的章节节点");
            // 步骤1：查找该章节节点下所有携带课件的子节点
            List<CourseSection> sectionsWithCourseware = findDescendantSectionsWithCourseware(comingRequest.getSection_head_str(), id);

            // 步骤2：从这些节点中提取课件 ID
            List<Integer> coursewareIds = new ArrayList<>();
            for (CourseSection section : sectionsWithCourseware) {
                if (section.getCoursewareId() != null && section.getCoursewareId() != 0) {
                    coursewareIds.add(section.getCoursewareId());
                }
            }

            // 步骤3：根据课件 ID 获取课件信息（从中获取 file_id）
            if (!coursewareIds.isEmpty()) {
                List<Courseware> coursewareList = coursewareService.getCoursewaresByIds(coursewareIds);

                List<Integer> fileIds = new ArrayList<>();
                for (Courseware cw : coursewareList) {
                    if (cw.getFileId() != null && cw.getFileId() != 0) {
                        fileIds.add(cw.getFileId());
                    }
                    //步骤4: 删除这些课件
                    coursewareService.deleteCourseware(cw.getId());
                }

                // 步骤5：删除文件
                if (!fileIds.isEmpty()) {
                    for (Integer fileId : fileIds) {
                        fileService.deleteFile(fileId);
                    }
                }


            }
//
        }

        //接下来删除对应的章节节点（课件的服务层会处理好更新章节节点的操作）
        CourseSection courseSection = new CourseSection();

//        System.out.println("接下来展示comingRequest的值");
//        System.out.println(comingRequest.toString());



        courseSection.setSection_id(comingRequest.getChapter_id()); // 前端必须传 section_id
        courseSection.setTitle(comingRequest.getSection_title_name());
        courseSection.setCourseId(id);
        // 设置章节级别
        String[] levels = comingRequest.getSection_head_str().split("-");
        if (levels.length > 0) courseSection.setChapterLevel1(Integer.parseInt(levels[0]));
        if (levels.length > 1) courseSection.setChapterLevel2(Integer.parseInt(levels[1]));
        if (levels.length > 2) courseSection.setChapterLevel3(Integer.parseInt(levels[2]));
        if (levels.length > 3) courseSection.setChapterLevel4(Integer.parseInt(levels[3]));
        //接下来删除所有在该章节节点以下的及该章节本身，之后更新在这个节点之后的兄弟节点及兄弟节点的子节点们
        deleteCourseSection(courseSection, deleteAll);

        return Result.success("课件章节删除成功");
    }

}
