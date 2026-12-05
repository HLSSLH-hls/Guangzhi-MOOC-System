package com.coursemgnsystem.dao;

import com.coursemgnsystem.dtos.courseHomePageRequest;
import com.coursemgnsystem.dtos.courseResults;
import com.coursemgnsystem.dtos.courseSearchParams;
import com.coursemgnsystem.entity.course.CoursesVersion;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

public interface CoursesVersionDao extends Mapper<CoursesVersion>
{
    List<CoursesVersion> findCoursesBySearch(courseSearchParams searchParams);


    // 更新学科分类代码为特定数值的课程，将其学科分类代码更新为NULL
    int updateSubjectCategoryCodeToNull(Integer subjectCategoryId);

    Long countBySelectiveCourseSearch(courseSearchParams searchParams);


    //用于查询从主页来的
    List<courseResults> findByCourseMainPageSearch(courseHomePageRequest searchParams);

    //查询从主页来的总数
    Long countByCourseMainPageSearch(courseHomePageRequest searchParams);


}
