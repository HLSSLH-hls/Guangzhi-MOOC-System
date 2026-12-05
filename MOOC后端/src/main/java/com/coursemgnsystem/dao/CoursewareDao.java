package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.course.Courseware;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

public interface CoursewareDao extends Mapper<Courseware> {
    List<Courseware> selectByIds(@Param("ids") List<Integer> ids);

    // 插入 Courseware，并自动回填主键
    void insertSelectiveInMapper(Courseware courseware);

    // 更新courseware mapper
    void updateSelectiveInMapper(Courseware courseware);
}
