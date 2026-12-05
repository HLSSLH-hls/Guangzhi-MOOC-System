package com.coursemgnsystem.controller;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.entity.course.Courseware;
import com.coursemgnsystem.service.UserHistoryLogService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/user_action_logs")
public class UserHistoryLogController {
    @Resource
    private UserHistoryLogService userHistoryLogService;

//    // 获取一个课件的最新浏览时间
//    @GetMapping("/getLastViewTime")
//    public Result coursewareSelection() {
//        List<Courseware> cw =
//        return Result.success(cw);
//    }

}
