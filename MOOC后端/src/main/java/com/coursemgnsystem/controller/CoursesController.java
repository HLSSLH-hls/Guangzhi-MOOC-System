package com.coursemgnsystem.controller;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.course.Courses;

import com.coursemgnsystem.dtos.courseSearchParams;
import com.coursemgnsystem.service.CoursesService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/course")
public class CoursesController {

    @Autowired
    private CoursesService courseService;


    @GetMapping("/courseSelection")
    public Result courseSelection() {
        List<Courses> cs = courseService.getAllCourses();
        return Result.success(cs);
    }


    @PostMapping("/save")
    public Result save(@RequestBody Courses courses) {
        System.out.println("到达controller for save");
        System.out.println(courses);
        courseService.saveCourse(courses);
        return Result.success();
    }

    @PostMapping("/update")
    public Result update(@RequestBody Courses courses) {
        System.out.println("到达controller for update");
        System.out.println(courses);
        courseService.updateCourse(courses);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        System.out.println(id);
        courseService.deleteCourse(id);
        return Result.success();
    }
}
