package com.coursemgnsystem.entity.userInteraction;


import java.io.Serializable;
import java.util.Objects;

public class UserCoursewareRelationshipId implements Serializable {

    private Integer userID;

    public Integer getCoursewareID() {
        return coursewareID;
    }

    public void setCoursewareID(Integer coursewareID) {
        this.coursewareID = coursewareID;
    }

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    private Integer coursewareID;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserCoursewareRelationshipId)) return false;
        UserCoursewareRelationshipId that = (UserCoursewareRelationshipId) o;
        return Objects.equals(userID, that.userID) &&
                Objects.equals(coursewareID, that.coursewareID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userID, coursewareID);
    }

    // Getters and Setters ...
}

