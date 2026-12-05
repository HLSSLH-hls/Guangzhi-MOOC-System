package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.course.CourseSection;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

public interface CourseSectionDao extends Mapper<CourseSection> {
    List<CourseSection> selectByCourseVersionId(@Param("courseVersionId") int courseVersionId);
    // 添加 updateChapterLevelsForAdd 方法的签名
    void updateChapterLevelsForAdd(@Param("courseVersionId") int courseVersionId, @Param("pos") int pos,
                                   @Param("level1") Integer level1, @Param("level2") Integer level2,
                                   @Param("level3") Integer level3, @Param("level4") Integer level4);
    // 添加 updateChapterLevelsForDelete 方法的签名
    void updateChapterLevelsForDelete(@Param("courseVersionId") int courseVersionId, @Param("pos") int pos,
                                   @Param("level1") Integer level1, @Param("level2") Integer level2,
                                   @Param("level3") Integer level3, @Param("level4") Integer level4);
    void updateByCourseSectionMapSelective(CourseSection courseSection);
    // 添加 deleteChapterAndChildren 方法的签名
    void deleteChapterAndChildren(@Param("courseVersionId") int courseVersionId, @Param("pos") int pos,
                                  @Param("level1") Integer level1, @Param("level2") Integer level2,
                                  @Param("level3") Integer level3, @Param("level4") Integer level4);

    List<CourseSection> selectChildrenNodes(@Param("courseVersionId") int courseVersionId, @Param("pos") int pos,
                                            @Param("level1") Integer level1, @Param("level2") Integer level2,
                                            @Param("level3") Integer level3);
}
