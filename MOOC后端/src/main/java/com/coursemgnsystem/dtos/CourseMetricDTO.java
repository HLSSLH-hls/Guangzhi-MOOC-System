package com.coursemgnsystem.dtos;

public class CourseMetricDTO {
    private String courseName;

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    private Double value;
}
