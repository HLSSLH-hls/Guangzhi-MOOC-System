package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.CoursewareDao;
import com.coursemgnsystem.entity.course.Courseware;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursewareService {
    @Resource
    private CoursewareDao coursewareDao;

    public List<Courseware> getAllCoursewares() {
        return coursewareDao.selectAll();
    }
    // 获取一批课件
    public List<Courseware> getCoursewaresByIds(List<Integer> ids){
        return coursewareDao.selectByIds(ids);
    }

//    public Result findCoursewaresBySearch(CourseSearchParams searchParams) {
//        Long resultTotalNum = coursewareDao.countBySelectiveSearch(searchParams);
//        List<Courseware> coursewares = coursewareDao.findCoursewaresBySearch(searchParams);
//        Result result = Result.success(coursewares);
//        result.setPageTotal(resultTotalNum);
//        return result;
//    }

    public Integer addCourseware(Courseware courseware) {
        coursewareDao.insertSelectiveInMapper(courseware);
        Integer id = courseware.getId();
        return id;
    }

    public void updateCourseware(Courseware courseware) {
        coursewareDao.updateSelectiveInMapper(courseware);
    }

    public void deleteCourseware(Integer id) {
        coursewareDao.deleteByPrimaryKey(id);
    }

}
