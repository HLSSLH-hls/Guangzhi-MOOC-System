package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.Admin;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

@Repository
public interface AdminDao extends Mapper<Admin> {
    @Select("select * from manager where id = 3")
    List<Admin> getAdmin();
}
