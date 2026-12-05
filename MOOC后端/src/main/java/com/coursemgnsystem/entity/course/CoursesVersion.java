package com.coursemgnsystem.entity.course;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "courses_version")
public class CoursesVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CourseVersionID")
    private Integer courseVersionId;

    @Column(name = "CourseID", nullable = false)
    private Integer courseId;

    @Column(name = "VersionNumber", nullable = false)
    private Integer versionNumber;

    @Column(name = "Published_Status", nullable = false)
    private String publishedStatus;

    @Column(name = "CourseName", nullable = false, length = 255)
    private String courseName;

    @Column(name = "CourseCode", nullable = false, length = 50)
    private String courseCode;

    @Column(name = "LearningObjective", columnDefinition = "TEXT")
    private String learningObjective;

    @Column(name = "CourseOverview", columnDefinition = "TEXT")
    private String courseOverview;

    @Column(name = "SubjectCategoryID")
    private Integer subjectCategoryId;

    @Column(name = "TeacherUserID", nullable = false)
    private Integer teacherUserId;

    @Column(name = "TeacherName", nullable = false, length = 255)
    private String teacherName;

    @Column(name = "Prerequisites", columnDefinition = "TEXT")
    private String prerequisites;

    @Column(name = "ReferenceInfo", columnDefinition = "TEXT")
    private String referenceInfo;

    @Column(name = "Course_Publish_Year")
    private Integer coursePublishYear;

    @Column(name = "CreateTime", nullable = false, updatable = false)
    private Timestamp createTime;

    @Column(name = "LastUpdated", nullable = false)
    private Timestamp lastUpdated;

    @Column(name = "CoursesPictureFileID")
    private Integer coursesPictureFileId;


    @Column(name = "IsDeleted")
    private Boolean isdeleted;


    public Boolean getIsdeleted() {
        return isdeleted;
    }

    public void setIsdeleted(Boolean isdeleted) {
        this.isdeleted = isdeleted;
    }

    // Getters and Setters

    public Integer getCourseVersionId() {
        return courseVersionId;
    }

    public void setCourseVersionId(Integer courseVersionId) {
        this.courseVersionId = courseVersionId;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public Integer getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getPublishedStatus() {
        return publishedStatus;
    }

    public void setPublishedStatus(String publishedStatus) {
        this.publishedStatus = publishedStatus;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getLearningObjective() {
        return learningObjective;
    }

    public void setLearningObjective(String learningObjective) {
        this.learningObjective = learningObjective;
    }

    public String getCourseOverview() {
        return courseOverview;
    }

    public void setCourseOverview(String courseOverview) {
        this.courseOverview = courseOverview;
    }

    public Integer getSubjectCategoryId() {
        return subjectCategoryId;
    }

    public void setSubjectCategoryId(Integer subjectCategoryId) {
        this.subjectCategoryId = subjectCategoryId;
    }

    public Integer getTeacherUserId() {
        return teacherUserId;
    }

    public void setTeacherUserId(Integer teacherUserId) {
        this.teacherUserId = teacherUserId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(String prerequisites) {
        this.prerequisites = prerequisites;
    }

    public String getReferenceInfo() {
        return referenceInfo;
    }

    public void setReferenceInfo(String referenceInfo) {
        this.referenceInfo = referenceInfo;
    }

    public Integer getCoursePublishYear() {
        return coursePublishYear;
    }

    public void setCoursePublishYear(Integer coursePublishYear) {
        this.coursePublishYear = coursePublishYear;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Timestamp getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Timestamp lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public Integer getCoursesPictureFileId() {
        return coursesPictureFileId;
    }

    public void setCoursesPictureFileId(Integer coursesPictureFileId) {
        this.coursesPictureFileId = coursesPictureFileId;
    }
}
