package com.coursemgnsystem.dao;


import com.coursemgnsystem.entity.course.SubjectCategory;

import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface SubjectCategoryDao extends Mapper<SubjectCategory> {

    @Select("SELECT * FROM SubjectCategory WHERE Creater_ID = #{creatorId}")
    List<SubjectCategory> findAllByCreator(@Param("creatorId") Integer creatorId);

    @Select("SELECT * FROM SubjectCategory WHERE subjectCategoryId = #{id}")
    List<SubjectCategory> findById(@Param("id") Integer id);

    void insertCategory(SubjectCategory subjectCategory);

    void updateSubjectCategory(SubjectCategory subjectCategory);


    void deleteById(@Param("id") Integer id);

}