package com.coursemgnsystem.controller;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.service.CoursewareService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/coursewares")
public class CoursewareController {

    @Resource
    private CoursewareService coursewareService;

    // 获取所有课件
    @GetMapping("/coursewareSelection")
    public Result coursewareSelection() {
        List<Courseware> cw = coursewareService.getAllCoursewares();
        return Result.success(cw);
    }

    // 新增课件
    @PostMapping("/add")
    public Result addCourseware(@RequestBody Courseware courseware) {
        coursewareService.addCourseware(courseware);
        return Result.success("课件新增成功");
    }

    // 修改课件
    @PutMapping("/update/{id}")
    public Result updateCourseware(@PathVariable Integer id, @RequestBody Courseware courseware) {
        courseware.setId(id);
        coursewareService.updateCourseware(courseware);
        return Result.success("课件修改成功");
    }

    // 删除课件
    @DeleteMapping("/{id}")
    public Result deleteCourseware(@PathVariable Integer id) {
        coursewareService.deleteCourseware(id);
        return Result.success("课件删除成功");
    }

    // 批量删除课件
    @PostMapping("/batch_delete")
    public Result deleteCoursewares(@RequestBody List<Integer> coursewareIds) {
        for (Integer id : coursewareIds) {
            coursewareService.deleteCourseware(id);
        }
        return Result.success("课件批量删除成功");
    }
}