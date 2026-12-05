package com.coursemgnsystem.entity.course;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "subjectcategory")
public class SubjectCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SubjectCategoryID")
    private Integer subjectCategoryId; // 分类唯一标识

    @Column(name = "CategoryName", nullable = false, length = 255)
    private String categoryName; // 分类名称

    @Column(name = "CategorySystemName", nullable = false, length = 255)
    private String categorySystemName; // 依据的分类体系

    @Column(name = "ParentCategoryID")
    private Integer parentCategoryId; // 父分类ID

    @Column(name = "CategoryCode", length = 50)
    private String categoryCode; // 分类体系代码（如 UNESCO 或其他权威分类）

    @Column(name = "CategoryDescription", columnDefinition = "TEXT")
    private String categoryDescription; // 分类描述

    @Column(name = "Depth")
    private Integer depth; // 分类深度

    @Column(name = "CreateTime", nullable = false, updatable = false)
    private Timestamp createTime; // 创建时间

    @Column(name = "Creater_ID", nullable = false)
    private Integer creater_Id; // 创建者ID

    // 构造函数
    public SubjectCategory() {
    }

    // Getter 和 Setter 方法
    public Integer getSubjectCategoryId() {
        return subjectCategoryId;
    }

    public void setSubjectCategoryId(Integer subjectCategoryId) {
        this.subjectCategoryId = subjectCategoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategorySystemName() {
        return categorySystemName;
    }

    public void setCategorySystemName(String categorySystemName) {
        this.categorySystemName = categorySystemName;
    }

    public Integer getParentCategoryId() {
        return parentCategoryId;
    }

    public void setParentCategoryId(Integer parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCategoryDescription() {
        return categoryDescription;
    }

    public void setCategoryDescription(String categoryDescription) {
        this.categoryDescription = categoryDescription;
    }

    public Integer getDepth() {
        return depth;
    }

    public void setDepth(Integer depth) {
        this.depth = depth;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Integer getCreater_Id() {
        return creater_Id;
    }

    public void setCreater_Id(Integer creater_Id) {
        this.creater_Id = creater_Id;
    }

    // toString 方法
    @Override
    public String toString() {
        return "SubjectCategory{" +
                "subjectCategoryId=" + subjectCategoryId +
                ", categoryName='" + categoryName + '\'' +
                ", categorySystemName='" + categorySystemName + '\'' +
                ", parentCategoryId=" + parentCategoryId +
                ", categoryCode='" + categoryCode + '\'' +
                ", categoryDescription='" + categoryDescription + '\'' +
                ", depth=" + depth +
                ", createTime=" + createTime +
                ", createrId=" + creater_Id +
                '}';
    }
}
