package com.coursemgnsystem.entity.userInteraction;
import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "UserCoursewareRelationship")
@IdClass(UserCoursewareRelationshipId.class)
public class UserCoursewareRelationship implements Serializable {

    @Id
    @Column(name = "UserID", nullable = false)
    private Integer userID;

    @Id
    @Column(name = "CoursewareID", nullable = false)
    private Integer coursewareID;

    @Column(name = "CreateStatus", nullable = false)
    private Byte createStatus;

    @Column(name = "CollectStatus", nullable = false)
    private Byte collectStatus;

    @Column(name = "Viewed", nullable = false)
    private Byte viewed;

    @Column(name = "CommentStatus", nullable = false)
    private Byte commentStatus;

    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public Integer getCoursewareID() {
        return coursewareID;
    }

    public void setCoursewareID(Integer coursewareID) {
        this.coursewareID = coursewareID;
    }

    public Byte getCreateStatus() {
        return createStatus;
    }

    public void setCreateStatus(Byte createStatus) {
        this.createStatus = createStatus;
    }

    public Byte getCollectStatus() {
        return collectStatus;
    }

    public void setCollectStatus(Byte collectStatus) {
        this.collectStatus = collectStatus;
    }

    public Byte getViewed() {
        return viewed;
    }

    public void setViewed(Byte viewed) {
        this.viewed = viewed;
    }

    public Byte getCommentStatus() {
        return commentStatus;
    }

    public void setCommentStatus(Byte commentStatus) {
        this.commentStatus = commentStatus;
    }

    public Byte getCompleteStatus() {
        return completeStatus;
    }

    public void setCompleteStatus(Byte completeStatus) {
        this.completeStatus = completeStatus;
    }

    @Column(name = "CompleteStatus", nullable = false)
    private Byte completeStatus;

    // Getters and Setters ...
}


