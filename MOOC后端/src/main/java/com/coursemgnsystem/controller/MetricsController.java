package com.coursemgnsystem.controller;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.dtos.MetricRankingResponse;
import com.coursemgnsystem.service.CourseMetricService;
import com.coursemgnsystem.service.StatsService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/metrics")
public class MetricsController {

    @Resource
    private CourseMetricService courseMetricsService;

    @Resource
    private StatsService statsService;

    @GetMapping("/rankings/{userId}/{userType}")
    public Result getCourseMetricRankings(@PathVariable int userId, @PathVariable String userType) {
        MetricRankingResponse result = courseMetricsService.getCourseMetricsByUser(userId,userType);
        return Result.success(result);
    }

    @GetMapping("/stats/course/{courseVersionId}")
    public Result getSingleCourseMetrics(@PathVariable int courseVersionId) {
        List<Object> courseStats = courseMetricsService.getSingleCourseMetricsByCourseVersionId(courseVersionId);
        return Result.success(courseStats);
    }

    @GetMapping("/stats/admin/{userId}/{userType}")
    public Result getCourseMetricStats(@PathVariable int userId, @PathVariable String userType) {
        Map<String, Object> adminStats = statsService.getSummaryStats(userType, userId);
        return Result.success(adminStats);
    }

    @GetMapping("/stats/course_category")
    public Result getCourseCategoryStats() {
        Map<String,Object> courseCategoriesStats = courseMetricsService.getCourseCategoryMetrics();
        return Result.success(courseCategoriesStats);
    }

}
