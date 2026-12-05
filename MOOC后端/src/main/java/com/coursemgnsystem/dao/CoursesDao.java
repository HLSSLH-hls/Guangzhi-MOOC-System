package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.course.Courses;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface CoursesDao extends Mapper<Courses>
{
    @Select("SELECT * FROM courses WHERE CourseID = #{courseId}")
    List<Courses> findCoursesByID(@Param("courseId") Integer courseId);

    void insertCourses(@Param("courses") Courses courses);

}
