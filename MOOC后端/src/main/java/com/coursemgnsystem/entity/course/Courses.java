package com.coursemgnsystem.entity.course;


import javax.persistence.*;
import java.sql.Timestamp;

public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CourseID")
    private Integer courseId;

    @Column(name = "CreateTime", nullable = false)
    private Timestamp createTime;

    @Column(name = "LastUpdated", nullable = false)
    private Timestamp lastUpdated;

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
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
    // toString 方法，方便打印调试
    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", createTime=" + createTime +
                ", lastUpdated=" + lastUpdated +
                '}';
    }
}


