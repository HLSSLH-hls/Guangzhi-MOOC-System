package com.coursemgnsystem.dao;

import com.coursemgnsystem.dtos.CourseMetricDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface courseMetricsdao {
    List<CourseMetricDTO> selectTopLikedCoursesByUser(@Param("userId") int userId, @Param("userType") String userType);
    List<CourseMetricDTO> selectTopFavoritedCoursesByUser(@Param("userId") int userId,  @Param("userType") String userType);
    List<CourseMetricDTO> selectTopRatedCoursesByUser(@Param("userId") int userId,  @Param("userType") String userType);
    List<CourseMetricDTO> selectTopViewedCoursesByUser(@Param("userId") int userId,  @Param("userType") String userType);

    List<Map<String, Object>> getCoursewareCreateStatsByDay(@Param("courseVersionId") int courseVersionId);
    List<Map<String, Object>> getCoursewareTypeDistribution(@Param("courseVersionId") int courseVersionId);
    List<Map<String, Object>> getCourseRatingDistribution(@Param("courseVersionId") int courseVersionId);

    List<Map<String, Object>> selectParentCategoriesWithCourseCount();
    List<Map<String, Object>> selectChildCategoriesWithCourseCount();

}
