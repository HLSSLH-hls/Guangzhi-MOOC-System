package com.coursemgnsystem.entity.course;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name = "courseware")
public class Courseware {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id; // 课件唯一标识

    @Column(name = "type", nullable = false, length = 255)
    private String type; // 课件类型

    @Column(name = "related_entity_id")
    private Integer relatedEntityId; // 关联实体ID

    @Column(name = "title", nullable = false, length = 255)
    private String title; // 课件标题

    @Column(name = "description", columnDefinition = "TEXT")
    private String description; // 课件描述

    @Column(name = "content")
    private String content; // 课件内容

    @Column(name = "file_id")
    private Integer fileId; // 文件ID

    @Column(name = "file_size", columnDefinition = "BIGINT COMMENT '课件文件大小，单位是字节、KB、MB等'")
    private Long fileSize; // 课件文件大小

    @Column(name = "created_at", nullable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt; // 创建时间

    @Column(name = "updated_at", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt; // 更新时间

    // 构造函数
    public Courseware() {
    }

    // Getter 和 Setter 方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getRelatedEntityId() {
        return relatedEntityId;
    }

    public void setRelatedEntityId(Integer relatedEntityId) {
        this.relatedEntityId = relatedEntityId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getFileId() {
        return fileId;
    }

    public void setFileId(Integer fileId) {
        this.fileId = fileId;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    // toString 方法
    @Override
    public String toString() {
        return "Courseware{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", relatedEntityId=" + relatedEntityId +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", content='" + content + '\'' +
                ", fileId=" + fileId +
                ", fileSize=" + fileSize +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
enum MaterialType {
    VIDEO, AUDIO, PICTURE, PPT, PDF, RICHTEXT, QUIZ, ASSIGNMENT, OTHER_FILE
}

enum Status {
    DRAFT, PUBLISHED
}