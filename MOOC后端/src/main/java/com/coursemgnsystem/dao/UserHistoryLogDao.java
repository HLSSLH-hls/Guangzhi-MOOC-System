package com.coursemgnsystem.dao;

import com.coursemgnsystem.entity.User;
import com.coursemgnsystem.entity.userInteraction.UserActionHistoryLogs;
import tk.mybatis.mapper.common.Mapper;

public interface UserHistoryLogDao extends Mapper<UserActionHistoryLogs> {

}
