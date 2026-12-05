package com.coursemgnsystem.entity.userInteraction;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "UserActionHistoryLogs")
public class UserActionHistoryLogs {
    public Long getLogId() {
        return logId;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public Long getObjectId() {
        return objectId;
    }

    public void setObjectId(Long objectId) {
        this.objectId = objectId;
    }

    public String getObjectType() {
        return objectType;
    }

    public void setObjectType(String objectType) {
        this.objectType = objectType;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long logId;

    @Column(name = "object_id", nullable = false)
    private Long objectId;

    @Column(name = "object_type", nullable = false, length = 50)
    private String objectType;

    @Column(name = "action", nullable = false, length = 50)
    private String action;

    @Column(name = "metadata", columnDefinition = "JSON")
    private String metadata;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    // Getters and Setters ...

}
