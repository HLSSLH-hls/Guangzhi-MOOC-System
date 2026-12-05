package com.coursemgnsystem.controller;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.userInteraction.UserCourseRelationship;
import com.coursemgnsystem.service.CourseSectionService;
import com.coursemgnsystem.service.CourseUserInteractionService;
import com.coursemgnsystem.service.CoursewareService;
import com.coursemgnsystem.service.FileService;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/course_user_interaction")
public class CourseUserInteractionController {


    @Resource
    private CourseUserInteractionService courseUserInteractionService;

    @GetMapping("getByUserCourse/{userId}/{courseVersionId}")
    public Result getByUserCourse(@PathVariable Integer userId, @PathVariable Integer courseVersionId) {

        UserCourseRelationship rel = courseUserInteractionService.getByUserAndCourse(userId, courseVersionId);
        if (rel == null) {
            return Result.error("记录不存在");
        }
        return Result.success(rel);

    }
    @PostMapping("updateByUserCourse/{userId}/{courseVersionId}")
    public Result updateByUserCourse(@PathVariable Integer userId, @PathVariable Integer courseVersionId, @RequestBody UserCourseRelationship ur) {
        //System.out.println(ur.getLikeStatus());
        boolean updated = courseUserInteractionService.updateByUserAndCourse(userId, courseVersionId, ur);
        if(updated){
            return Result.success("更新成功");
        }
        return Result.error("更新失败");

    }
}
