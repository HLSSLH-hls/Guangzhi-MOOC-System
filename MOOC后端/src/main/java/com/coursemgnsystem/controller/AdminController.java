package com.coursemgnsystem.controller;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.Admin;
import com.coursemgnsystem.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/admin")
public class AdminController {
    /**/

    @Resource
    private AdminService adminService;

    @GetMapping("/getError")
    public Result testError(){
        return Result.error("MY error message");
    }

    @GetMapping("/getAdmin")
    public Result GetAdmin(){
        List<Admin> ls = adminService.getAlladmin();
        return Result.success(ls);
    }







}
