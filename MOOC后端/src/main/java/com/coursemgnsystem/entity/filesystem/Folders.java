package com.coursemgnsystem.entity.filesystem;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "Folders")
public class Folders {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FolderID")
    private Integer folderID;

    @Column(name = "FolderName", nullable = false, length = 255)
    private String folderName;

    @Column(name = "CreateTime")
    private Timestamp createTime;

    public Timestamp getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(Timestamp modifyTime) {
        this.modifyTime = modifyTime;
    }

    @Column(name = "ModifyTime")
    private Timestamp modifyTime;

    @Column(name = "ParentFolderID")
    private Integer parentFolderID;

    @Column(name = "creatorID")
    private Integer creatorID;

    @Column(name = "folder_flag")
    private String folderFlag;

    @Column(name = "folderNameIncludeFlag")
    private String folderNameIncludeFlag;

    public Integer getFolderID() {
        return folderID;
    }

    public void setFolderID(Integer folderID) {
        this.folderID = folderID;
    }

    public String getFolderNameIncludeFlag() {
        return folderNameIncludeFlag;
    }

    public void setFolderNameIncludeFlag(String folderNameIncludeFlag) {
        this.folderNameIncludeFlag = folderNameIncludeFlag;
    }

    public String getFolderFlag() {
        return folderFlag;
    }

    public void setFolderFlag(String folderFlag) {
        this.folderFlag = folderFlag;
    }

    public Integer getCreatorID() {
        return creatorID;
    }

    public void setCreatorID(Integer creatorID) {
        this.creatorID = creatorID;
    }

    public Integer getParentFolderID() {
        return parentFolderID;
    }

    public void setParentFolderID(Integer parentFolderID) {
        this.parentFolderID = parentFolderID;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public String getFolderName() {
        return folderName;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }


    // Getters and Setters
    // ...
}