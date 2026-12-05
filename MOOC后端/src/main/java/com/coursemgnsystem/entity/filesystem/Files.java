package com.coursemgnsystem.entity.filesystem;

import javax.persistence.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;

@Entity
@Table(name = "Files")
public class Files {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FileID")
    private Integer fileId;

    @Column(name = "FileName", nullable = false, length = 255)
    private String fileName;

    public String getFile_flag() {
        return file_flag;
    }

    public void setFile_flag(String file_flag) {
        this.file_flag = file_flag;
    }

    public String getFileNameIncludeFlag() {
        return fileNameIncludeFlag;
    }

    public void setFileNameIncludeFlag(String fileNameIncludeFlag) {
        this.fileNameIncludeFlag = fileNameIncludeFlag;
    }

    @Column(name = "file_flag")
    private String file_flag;

    @Column(name = "fileNameIncludeFlag")
    private String fileNameIncludeFlag;

    @Column(name = "FileSize")
    private Long fileSize;

    @Column(name = "FileType", length = 50)
    private String fileType;

    @Column(name = "CourseWareType", length = 50)
    private String courseWareType;

    @Column(name = "UploadTime")
    private Timestamp uploadTime;

    @Column(name = "ModifyTime")
    private Timestamp modifyTime;

    @Column(name = "FilePath", length = 255)
    private String filePath;

    @Column(name = "uploaderID")
    private Integer uploaderID;

    public Integer getFileId() {
        return fileId;
    }

    public void setFileId(Integer fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getCourseWareType() {
        return courseWareType;
    }

    public void setCourseWareType(String courseWareType) {
        this.courseWareType = courseWareType;
    }

    public Timestamp getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(Timestamp modifyTime) {
        this.modifyTime = modifyTime;
    }

    public Timestamp getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(Timestamp uploadTime) {
        this.uploadTime = uploadTime;
    }

    public Integer getUploaderID() {
        return uploaderID;
    }

    public void setUploaderID(Integer uploaderID) {
        this.uploaderID = uploaderID;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }


    public Path toPath() {
        return Paths.get(this.filePath);
    }
    // Getters and Setters
    // ...
}