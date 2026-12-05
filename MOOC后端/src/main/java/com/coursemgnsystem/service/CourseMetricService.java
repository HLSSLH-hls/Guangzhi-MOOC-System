package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.courseMetricsdao;
import com.coursemgnsystem.dtos.CourseMetricDTO;
import com.coursemgnsystem.dtos.MetricRankingResponse;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
public class CourseMetricService {
    @Resource
    courseMetricsdao CourseMetricsdao;

    public MetricRankingResponse getCourseMetricsByUser(int userId, String userType) {



        List<CourseMetricDTO> likes = CourseMetricsdao.selectTopLikedCoursesByUser(userId, userType);
        List<CourseMetricDTO> favorites = CourseMetricsdao.selectTopFavoritedCoursesByUser(userId,userType);
        List<CourseMetricDTO> ratings = CourseMetricsdao.selectTopRatedCoursesByUser(userId, userType);
        List<CourseMetricDTO> views = CourseMetricsdao.selectTopViewedCoursesByUser(userId, userType);

        MetricRankingResponse response = new MetricRankingResponse();
        response.setLikes(likes);
        response.setFavorites(favorites);
        response.setRatings(ratings);
        response.setViews(views);
        return response;
    }


    //包含课程页面需要展示的三种图，1是课件创建时间折线图，2是评分分布图，3是课件类型分布图
    public List<Object> getSingleCourseMetricsByCourseVersionId(int courseVersionId) {
        List<Object> res_list = new ArrayList<>();

        List<Map<String, Object>> statsByDay = CourseMetricsdao.getCoursewareCreateStatsByDay(courseVersionId);
        List<Map<String, Object>> cswareTpDistr =CourseMetricsdao.getCoursewareTypeDistribution(courseVersionId);
        List<Map<String, Object>> csRatingDistr =CourseMetricsdao.getCourseRatingDistribution(courseVersionId);

        res_list.add(statsByDay);
        res_list.add(cswareTpDistr);
        res_list.add(csRatingDistr);

        return res_list;
    }

    //统计一级课程学科分类，二级课程学科分类的不同分类下的课程数量
    public Map<String, Object> getCourseCategoryMetrics(){
        List<Map<String, Object>> parentCategories = CourseMetricsdao.selectParentCategoriesWithCourseCount();
        List<Map<String, Object>> childCategories = CourseMetricsdao.selectChildCategoriesWithCourseCount();

        // 构造前端节点和links数据
        List<Map<String, Object>> nodes = new ArrayList<>();
        List<Map<String, Object>> links = new ArrayList<>();

        // 先放一级分类节点，category = 0
        for (Map<String, Object> parent : parentCategories) {
//            BigDecimal parentCount = (BigDecimal) ;
//            Integer parentCourseCount = Integer.valueOf(parentCount.toString());
            nodes.add(Map.of(
                    "name", parent.get("ParentCategoryName"),
                    "id", parent.get("ParentCategoryID"),
                    "value", parent.get("ParentCourseCount"),
                    "symbolSize", parent.get("ParentCourseCount"),
                    "category", 0
            ));
        }

        // 放二级分类节点，category = 1
        for (Map<String, Object> child : childCategories) {
//            BigDecimal childCount = (BigDecimal) child.get("CourseCount");
//            Integer childCourseCount = Integer.valueOf(childCount.toString());
            nodes.add(Map.of(
                    "name", child.get("CategoryName"),
                    "id", child.get("SubjectCategoryID"),
                    "value", child.get("CourseCount"),
                    "symbolSize", child.get("CourseCount"),
                    "category", 1
            ));
            // 连接指向父节点，用父id找对应parent名称
            Object parentId = child.get("ParentCategoryID");
            // 找对应父分类名称
            String parentName = parentCategories.stream()
                    .filter(p -> p.get("ParentCategoryID").equals(parentId))
                    .map(p -> (String)p.get("ParentCategoryName"))
                    .findFirst().orElse(null);
            if (parentName != null) {
                links.add(Map.of("source", parentName, "target", child.get("CategoryName")));
            }
        }

        // 返回给前端的json示例结构
        Map<String, Object> result = Map.of(
                "nodes", nodes,
                "links", links
        );

        return result;

    }
}
