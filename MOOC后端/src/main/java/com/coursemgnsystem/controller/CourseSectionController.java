package com.coursemgnsystem.controller;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.dtos.coursewareRequest;
import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.service.CourseSectionService;
import com.coursemgnsystem.service.CoursewareService;
import com.coursemgnsystem.service.FileService;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/course-section")
public class CourseSectionController {



    @Resource
    private CourseSectionService courseSectionService;
    @Resource
    private CoursewareService coursewareService;

    // 获取所有课件章节
    @GetMapping("/all")
    public Result getAllCourseSections() {
        List<CourseSection> courseSections = courseSectionService.getAllCourseSections();
        return Result.success(courseSections);
    }

    // 根据课程ID获取课件章节
    @GetMapping("/{id}")
    public Result getCourseSectionById(@PathVariable int id) {
        List<CourseSection> courseSection = courseSectionService.getCourseSectionById(id);
        return Result.success(courseSection);
    }

    // 添加新的课件章节(从来的信息中，提取信息，如果是课件，则包括添加课件，如果不是课件，添加章节就行)，同时这种添加必然会改变后面的顺序，所以service
    //层会实现对应操作
    @PostMapping("/add/{course_version_id}")
    public Result addCourseSection(@RequestBody coursewareRequest comingRequest, @PathVariable int course_version_id) {
        // 处理章节/节
        CourseSection courseSection = new CourseSection();
        courseSection.setCourseId(course_version_id);
        courseSection.setTitle(comingRequest.getSection_title_name());
        courseSection.setCoursewareId(0);

        // 设置章节级别（这里需要根据 section_head_str 解析出层级）
        String[] levels = comingRequest.getSection_head_str().split("-");
        if (levels.length > 0) courseSection.setChapterLevel1(Integer.parseInt(levels[0]));
        if (levels.length > 1) courseSection.setChapterLevel2(Integer.parseInt(levels[1]));
        if (levels.length > 2) courseSection.setChapterLevel3(Integer.parseInt(levels[2]));
        if (levels.length > 3) courseSection.setChapterLevel4(Integer.parseInt(levels[3]));




        // 如果是课件，添加课件再赋 coursewareId
        if (comingRequest.isIs_courseware()) {
            Courseware courseware = new Courseware();
            courseware.setTitle(comingRequest.getSection_title_name());
            courseware.setType(comingRequest.getMaterial_type());
            courseware.setDescription(comingRequest.getBasic_info());
            courseware.setContent(comingRequest.getContent());
            courseware.setFileId(comingRequest.getFile_id());
            courseware.setFileSize(comingRequest.getFile_size() != null ? comingRequest.getFile_size().longValue() : null);
            Integer current_id = coursewareService.addCourseware(courseware);

            courseSection.setCoursewareId(current_id); // 添加以后得到ID
            courseSection.setCourseware(true);
        } else {
            courseSection.setCourseware(false);
        }
        courseSectionService.addCourseSection(courseSection);

        return Result.success("课件章节添加成功");
    }

    // 更新课件章节，及课件

    @PutMapping("/update/{course_version_id}")
    public Result updateCourseSection(@RequestBody coursewareRequest comingRequest, @PathVariable int course_version_id) {

        //如果是课件，则先更新课件
        //如果是章或节，则更新courseSection即可
        // 先根据前端传递的信息找到对应的 CourseSection
        CourseSection courseSection = new CourseSection();

        courseSection.setSection_id(comingRequest.getChapter_id()); // 前端必须传 section_id
        courseSection.setTitle(comingRequest.getSection_title_name());
        courseSection.setCourseId(course_version_id);



        // 设置章节级别
        String[] levels = comingRequest.getSection_head_str().split("-");
        if (levels.length > 0) courseSection.setChapterLevel1(Integer.parseInt(levels[0]));
        if (levels.length > 1) courseSection.setChapterLevel2(Integer.parseInt(levels[1]));
        if (levels.length > 2) courseSection.setChapterLevel3(Integer.parseInt(levels[2]));
        if (levels.length > 3) courseSection.setChapterLevel4(Integer.parseInt(levels[3]));

        if (comingRequest.isIs_courseware()) {
            //System.out.println("遇到courseware,更新courseware");
            // 更新课件信息（注意要有课件ID）
            Courseware courseware = new Courseware();
            courseware.setId(comingRequest.getCourseware_id()); // 课件 ID 要传递,作为更新的主键
            courseware.setTitle(comingRequest.getSection_title_name());
            courseware.setType(comingRequest.getMaterial_type());
            courseware.setDescription(comingRequest.getBasic_info());
            courseware.setContent(comingRequest.getContent());
            courseware.setFileId(comingRequest.getFile_id());
            courseware.setFileSize(comingRequest.getFile_size() != null ? comingRequest.getFile_size().longValue() : null);
            //System.out.println(courseware.toString());
            courseSection.setCoursewareId(comingRequest.getCourseware_id());
            courseSection.setCourseware(true);
            coursewareService.updateCourseware(courseware);
        }

//        System.out.println(courseSection.getCourseId());
//        System.out.println(courseSection.getChapterLevel1());
//        System.out.println(courseSection.getChapterLevel2());
//        System.out.println(courseSection.getChapterLevel3());
//        System.out.println(courseSection.getChapterLevel4());
//        System.out.println(courseSection.isCourseware());
//        System.out.println(courseSection.getTitle());
//        System.out.println(courseSection.getAt_level());

        // 更新章节（主要是标题，课件的标题变了，体现在章节上，所以无论如何都要更新章节）
        courseSectionService.updateCourseSection(courseSection);


        return Result.success("课件章节更新成功");
    }

    // 删除课件章节
    @PostMapping("/delete/{id}")
    public Result deleteCourseSection(@RequestBody coursewareRequest comingRequest,@PathVariable int id) {
        return PublicDeleteFunc(comingRequest,id);
    }

    @PutMapping("/batch_delete/{id}" )
    public Result batchDelete(@RequestBody List<coursewareRequest> comingRequests,@PathVariable int id) {
        for(coursewareRequest comingRequest : comingRequests){
            PublicDeleteFunc(comingRequest,id);
        }
        return Result.success();
    }

    // 生成课件目录树
    @GetMapping("/tree/{course_version_id}")
    public Result getCourseSectionTree(@PathVariable int course_version_id) {
        List<TreeNode<coursewareRequest>> tree = courseSectionService.buildCourseSectionTree(course_version_id);
        return Result.success(tree);
    }


    //公共删除函数，可供batchdelete和普通delete使用，删除当前章节及子章节及包含的课件和文件
    public Result PublicDeleteFunc(coursewareRequest comingRequest, int id){
        return courseSectionService.DeleteFunction(comingRequest,id, false);
    }


}