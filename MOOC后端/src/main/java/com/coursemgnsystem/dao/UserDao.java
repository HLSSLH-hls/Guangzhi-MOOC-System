package com.coursemgnsystem.dao;


import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.UserType;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;
import java.util.Map;

@Repository
public interface UserDao extends Mapper<User> {
    // 根据选择的内容查找
    List<User> findBySelective(@Param("params") Map<String, Object> params);

    // 看看这条查询语句返回多少数据
    Long countBySelective(@Param("params") Map<String, Object> params);

    // 插入用户信息
    void insertUser(User user);

    // 更新用户信息
    void updateUserSelective(User user);

    // 根据 ID 删除用户
    void deleteUserById(@Param("id") Integer id);
}