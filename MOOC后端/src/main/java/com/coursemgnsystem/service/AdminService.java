package com.coursemgnsystem.service;

import com.coursemgnsystem.dao.AdminDao;
import com.coursemgnsystem.entity.Admin;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Resource
    private AdminDao adminDao;

    public List<Admin> getAlladmin() {

        return adminDao.selectAll();
    }

}
