package com.coursemgnsystem.service;


import com.coursemgnsystem.dao.CoursesDao;
import com.coursemgnsystem.entity.course.Courses;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CoursesService
{
    @Resource
    private CoursesDao coursesDao;

    public List<Courses> getAllCourses() {

        return coursesDao.selectAll();
    }

    public List<Courses> findCoursesBySearch(Integer courseId) {
        // 调用DAO层的方法

        //System.out.println(coursesDao.findCoursesBySearch(s).toString());
        return coursesDao.findCoursesByID(courseId);
    }

    public void saveCourse(Courses course) {
        coursesDao.insertCourses(course);

    }

    public void updateCourse(Courses course) {
        coursesDao.updateByPrimaryKeySelective(course);
    }

    public void deleteCourse(Integer id) {
        coursesDao.deleteByPrimaryKey(id);
    }
}
