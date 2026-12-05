package com.coursemgnsystem.controller;

import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.entity.course.SubjectCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.coursemgnsystem.service.SubjectCategoryService;


import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/subject-categories")
public class SubjectCategoryController {

    @Autowired
    private SubjectCategoryService subjectCategoryService;

    // 获取全部分类并构造树（仅限创建者为 ID = 11）
    @GetMapping("/tree")
    public Result getCategoryTree() {
        return Result.success(subjectCategoryService.getTreeByCreator(11));
    }

    // 新增分类
    @PostMapping("/addCategory")
    public Result addCategory(@RequestBody SubjectCategory subjectCategory) {
        System.out.println(subjectCategory.toString());
        subjectCategoryService.addCategory(subjectCategory);

        return Result.success("学科分类新增成功");
    }

    // 修改分类
    @PutMapping("/update/{id}")
    public Result updateCategory(@PathVariable Integer id, @RequestBody SubjectCategory subjectCategory) {
        subjectCategory.setSubjectCategoryId(id);
        subjectCategoryService.updateCategory(subjectCategory);
        return Result.success("学科分类修改成功");
    }

    // 删除分类
    @DeleteMapping("/{id}")
    public Result deleteCategory(@PathVariable Integer id) {
        subjectCategoryService.deleteCategory(id);
        return Result.success("学科分类删除成功");
    }

    // 批量删除分类

    @PutMapping("/batch_delete")
    public Result deleteCategories(@RequestBody List<SubjectCategory> SC) {
        System.out.println("接收到的删除数据: ");
        System.out.println(SC);
        for (SubjectCategory sc : SC) {
            subjectCategoryService.deleteCategory(sc.getSubjectCategoryId());
        }
        return Result.success("学科分类批量删除成功");
    }
}
