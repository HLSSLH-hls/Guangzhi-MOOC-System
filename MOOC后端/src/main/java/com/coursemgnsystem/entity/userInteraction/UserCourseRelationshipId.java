package com.coursemgnsystem.entity.userInteraction;

import java.io.Serializable;
import java.util.Objects;

public class UserCourseRelationshipId implements Serializable {

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public Integer getCourseVersionID() {
        return courseVersionID;
    }

    public void setCourseVersionID(Integer courseVersionID) {
        this.courseVersionID = courseVersionID;
    }

    private Integer userID;
    private Integer courseVersionID;

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserCourseRelationshipId)) return false;
        UserCourseRelationshipId that = (UserCourseRelationshipId) o;
        return Objects.equals(userID, that.userID) &&
                Objects.equals(courseVersionID, that.courseVersionID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userID, courseVersionID);
    }

    // Getters and Setters ...
}
