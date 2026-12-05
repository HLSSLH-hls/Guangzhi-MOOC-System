package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.StatsDao;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StatsService {

    @Resource
    private StatsDao statsDao;

    public Map<String, Object> getSummaryStats(String userType, Integer userId) {
        switch (userType) {
            case "Manager":
                return statsDao.getAdminSummaryStats();
            case "Teacher":
                return statsDao.getTeacherSummaryStats(userId);
            case "Learner":
                return statsDao.getLearnerSummaryStats(userId);
            default:
                throw new IllegalArgumentException("Invalid user type");
        }
    }

}
