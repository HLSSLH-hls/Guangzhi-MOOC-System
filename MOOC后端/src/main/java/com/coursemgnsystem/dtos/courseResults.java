package com.coursemgnsystem.dtos;

public class courseResults {
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    private Integer id;
    private String courseName;
    private int likeNumber;
    private int collectNumber;
    private int rateNumber;
    private double rateScore;
    private String teacherName;
    private int commentNumber;

    public int getViewNumber() {
        return viewNumber;
    }

    public void setViewNumber(int viewNumber) {
        this.viewNumber = viewNumber;
    }

    public int getCommentNumber() {
        return commentNumber;
    }

    public void setCommentNumber(int commentNumber) {
        this.commentNumber = commentNumber;
    }

    private int viewNumber;

    public int getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(int versionNumber) {
        this.versionNumber = versionNumber;
    }

    private int versionNumber;

    // Getters and Setters
    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getLikeNumber() {
        return likeNumber;
    }
    public void setLikeNumber(int likeNumber) {
        this.likeNumber = likeNumber;
    }

    public int getCollectNumber() {
        return collectNumber;
    }
    public void setCollectNumber(int collectNumber) {
        this.collectNumber = collectNumber;
    }

    public int getRateNumber() {
        return rateNumber;
    }
    public void setRateNumber(int rateNumber) {
        this.rateNumber = rateNumber;
    }

    public double getRateScore() {
        return rateScore;
    }
    public void setRateScore(double rateScore) {
        this.rateScore = rateScore;
    }

    public String getTeacherName() {
        return teacherName;
    }
    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    @Override
    public String toString() {
        return "CourseResults{" +
                "courseName='" + courseName + '\'' +
                ", likeNumber=" + likeNumber +
                ", collectNumber=" + collectNumber +
                ", rateNumber=" + rateNumber +
                ", rateScore=" + rateScore +
                ", teacherName='" + teacherName + '\'' +
                '}';
    }
}
