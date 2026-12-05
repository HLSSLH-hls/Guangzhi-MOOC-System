package com.coursemgnsystem.service;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dao.CourseUserInteractionDao;
import com.coursemgnsystem.dao.CoursesDao;
import com.coursemgnsystem.dao.CoursesVersionDao;
import com.coursemgnsystem.dtos.courseHomePageRequest;
import com.coursemgnsystem.dtos.courseResults;
import com.coursemgnsystem.dtos.courseSearchParams;
import com.coursemgnsystem.entity.course.CourseSection;
import com.coursemgnsystem.entity.course.Courses;
import com.coursemgnsystem.entity.course.CoursesVersion;
import com.coursemgnsystem.entity.userInteraction.UserCourseRelationship;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesVersionService {
    @Resource
    private CoursesVersionDao coursesVersionDao;
    @Resource
    private CourseUserInteractionDao courseUserInteractionDao;



    public  CoursesVersion selectById(Integer id){
        return coursesVersionDao.selectByPrimaryKey(id);

    }
    public List<CoursesVersion> getAllCourses() {

        return coursesVersionDao.selectAll();
    }

    public Result findCoursesBySearch(courseSearchParams searchParams) {
        // 调用DAO层的方法
        //System.out.println(searchParams.toString());
        Long resultTotalNum = coursesVersionDao.countBySelectiveCourseSearch(searchParams);
        List<CoursesVersion> ls = coursesVersionDao.findCoursesBySearch(searchParams);
        Result result = Result.success(ls);
        result.setPageTotal(resultTotalNum);
        //System.out.println(result.getPageTotal());
        //System.out.println(coursesDao.findCoursesBySearch(s).toString());
        return result;
    }
    public Result findCoursesBySearchInMainPage(courseHomePageRequest searchParams){
//        System.out.println("!!!!!!!!!!!从课程主页搜索来的要求信息:");
//        System.out.println(searchParams.toString());
        Long resultTotalNum = coursesVersionDao.countByCourseMainPageSearch(searchParams);
        List<courseResults> ls = coursesVersionDao.findByCourseMainPageSearch(searchParams);
        Result result = Result.success(ls);
        result.setPageTotal(resultTotalNum);
        return result;
    }

    public void saveCourse(CoursesVersion course) {
//        System.out.println("后台展示课程！！！！！！");
//        System.out.println(course.toString());

        coursesVersionDao.insertSelective(course);

        // 插入 user-course relationship
        UserCourseRelationship rel = new UserCourseRelationship();
        rel.setUserID(course.getTeacherUserId());          // 创建者ID
        rel.setCourseVersionID(course.getCourseVersionId());            // 新创建课程ID
        rel.setCreateStatus((byte) 1);
        rel.setCollectStatus((byte) 0);
        rel.setLikeStatus((byte) 0);
        rel.setViewed((byte) 0);
        rel.setRateStatus((byte) 0);
        rel.setRateScore(0);
        rel.setCommentStatus((byte) 0);


        courseUserInteractionDao.upsertUserCourseRelationship(course.getTeacherUserId(),course.getCourseVersionId(),rel);

    }

    public int updateCourse(CoursesVersion course) {
       return coursesVersionDao.updateByPrimaryKeySelective(course);
    }

    public void deleteCourse(Integer id) {
        coursesVersionDao.deleteByPrimaryKey(id);
    }
}
