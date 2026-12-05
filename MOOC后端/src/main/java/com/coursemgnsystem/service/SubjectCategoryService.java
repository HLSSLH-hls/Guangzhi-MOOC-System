package com.coursemgnsystem.service;


import com.coursemgnsystem.common.Result;
import com.coursemgnsystem.common.TreeNode;
import com.coursemgnsystem.dao.CoursesVersionDao;
import com.coursemgnsystem.dao.SubjectCategoryDao;
import com.coursemgnsystem.entity.course.CoursesVersion;
import com.coursemgnsystem.entity.course.SubjectCategory;
import com.coursemgnsystem.utils.TreeNodeUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SubjectCategoryService {

    @Resource
    private SubjectCategoryDao subjectCategoryDao;
    @Resource
    private CoursesVersionDao coursesVersionDao;

    private TreeNodeUtil treeNodeUtil;

    // 获取树状分类
    public List<TreeNode<SubjectCategory>> getTreeByCreator(Integer creatorId) {
        List<SubjectCategory> categories = subjectCategoryDao.findAllByCreator(creatorId);
        return treeNodeUtil.buildSubjectCategoryTree(categories);
    }

    // 查找分类
    public SubjectCategory findById(Integer id) {
        List<SubjectCategory> category = subjectCategoryDao.findById(id);
        if (category != null && category.size() == 1) {
            return category.get(0);
        }
        return null;
    }

    // 新增分类
    public void addCategory(SubjectCategory subjectCategory) {
        subjectCategoryDao.insertCategory(subjectCategory);
    }

    // 修改分类
    public void updateCategory(SubjectCategory subjectCategory) {
        subjectCategoryDao.updateSubjectCategory(subjectCategory);
    }

    // 删除分类
    public void deleteCategory(Integer id) {

        subjectCategoryDao.deleteById(id);
        //如果课程里有该学科分类的话，设为未知
        coursesVersionDao.updateSubjectCategoryCodeToNull(id);
    }


}
