package com.coursemgnsystem.entity.userInteraction;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;


@Entity
@Table(name = "UserCourseRelationship")
@IdClass(UserCourseRelationshipId.class)
public class UserCourseRelationship implements Serializable {

    @Id
    @Column(name = "UserID", nullable = false)
    private Integer userID;

    @Id
    @Column(name = "CourseVersionID", nullable = false)
    private Integer courseVersionID;

    @Column(name = "CreateStatus", nullable = false)
    private Byte createStatus;

    @Column(name = "CollectStatus", nullable = false)
    private Byte collectStatus;

    @Column(name = "LikeStatus", nullable = false)
    private Byte likeStatus;

    @Column(name = "Viewed", nullable = false)
    private Byte viewed;

    @Column(name = "RateStatus", nullable = false)
    private Byte rateStatus;

    @Column(name = "RateScore")
    private Integer rateScore;

    @Column(name = "CommentStatus", nullable = false)
    private Byte commentStatus;

    @Override
    public String toString() {
        return "UserCourseRelationship{" +
                "userID=" + userID +
                ", courseVersionID=" + courseVersionID +
                ", createStatus=" + createStatus +
                ", collectStatus=" + collectStatus +
                ", likeStatus=" + likeStatus +
                ", viewed=" + viewed +
                ", rateStatus=" + rateStatus +
                ", rateScore=" + rateScore +
                ", commentStatus=" + commentStatus +
                '}';
    }

    public Integer getRateScore() {
        return rateScore;
    }

    public void setRateScore(Integer rateScore) {
        this.rateScore = rateScore;
    }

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

    public Byte getLikeStatus() {
        return likeStatus;
    }

    public void setLikeStatus(Byte likeStatus) {
        this.likeStatus = likeStatus;
    }

    public Byte getViewed() {
        return viewed;
    }

    public void setViewed(Byte viewed) {
        this.viewed = viewed;
    }

    public Byte getRateStatus() {
        return rateStatus;
    }

    public void setRateStatus(Byte rateStatus) {
        this.rateStatus = rateStatus;
    }

    public Byte getCommentStatus() {
        return commentStatus;
    }

    public void setCommentStatus(Byte commentStatus) {
        this.commentStatus = commentStatus;
    }


    // Getters and Setters ...
}



