package com.coursemgnsystem.dtos;

import org.springframework.web.multipart.MultipartFile;


public class FileUploadRequest {
    private MultipartFile file_content;
    private String file_name;
    private String file_path_for_request;//上传至相应的文件路径

    public String getFile_postfix() {
        return file_postfix;
    }

    public void setFile_postfix(String file_postfix) {
        this.file_postfix = file_postfix;
    }

    private String file_postfix;

    public String getFile_cs_type() {
        return file_cs_type;
    }

    public void setFile_cs_type(String file_cs_type) {
        this.file_cs_type = file_cs_type;
    }

    private String file_cs_type;

    public String getFile_name() {
        return file_name;
    }

    public void setFile_name(String file_name) {
        this.file_name = file_name;
    }

    public MultipartFile getFile_content() {
        return file_content;
    }

    public void setFile_content(MultipartFile file_content) {
        this.file_content = file_content;
    }

    public String getFile_path_for_request() {
        return file_path_for_request;
    }

    public void setFile_path_for_request(String file_path_for_request) {
        this.file_path_for_request = file_path_for_request;
    }




}
