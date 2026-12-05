package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.userInteraction.UserCourseRelationship;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

public interface CourseUserInteractionDao extends Mapper<UserCourseRelationship> {
    UserCourseRelationship selectByUserAndCourse(@Param("userId") Integer userId, @Param("courseVersionId") Integer courseVersionId);

    int upsertUserCourseRelationship(@Param("userId") Integer userId,
                              @Param("courseVersionId") Integer courseVersionId,
                              @Param("relationship") UserCourseRelationship relationship);
}

