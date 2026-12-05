package com.coursemgnsystem.dao;

import org.apache.ibatis.annotations.Param;

import java.util.Map;

public interface StatsDao {
    Map<String, Object> getAdminSummaryStats();
    Map<String, Object> getTeacherSummaryStats(@Param("userId") int courseVersionId);
    Map<String, Object> getLearnerSummaryStats(@Param("userId") int courseVersionId);
}
