package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.CourseUserInteractionDao;
import com.coursemgnsystem.entity.userInteraction.UserCourseRelationship;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseUserInteractionService {

    @Resource
    private CourseUserInteractionDao courseUserInteractionDao;

    public UserCourseRelationship getByUserAndCourse(Integer userId, Integer courseVersionId){
        return courseUserInteractionDao.selectByUserAndCourse(userId, courseVersionId);

    }

    @Transactional
    public boolean updateByUserAndCourse(Integer userId, Integer courseVersionId, UserCourseRelationship relationship){
        //System.out.println(relationship.toString());
        return courseUserInteractionDao.upsertUserCourseRelationship(userId, courseVersionId, relationship) > 0;
    }

}
