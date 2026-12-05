package com.coursemgnsystem.dtos;

public class coursewareRequest {
    private boolean is_chapter;//判断当前节点是否是章类型，否则是节类型或者是课件
    private boolean is_courseware;//判断当前节点是否是课件
    private boolean is_complete;//针对课件，目前的填写是否完整的判断
    private Integer chapter_id;//对应的章节在数据库中的ID

    public Integer getCourseware_id() {
        return courseware_id;
    }

    public void setCourseware_id(Integer courseware_id) {
        this.courseware_id = courseware_id;
    }

    public Integer getChapter_id() {
        return chapter_id;
    }

    public void setChapter_id(Integer chapter_id) {
        this.chapter_id = chapter_id;
    }

    private Integer courseware_id;//如果这个章节是课件，那么包含课件在数据库中的ID
    private String section_head_str;//比如1-3-5
    private String section_head_name;//比如第1-3-5节
    private String section_title_name;//课件或章节名称，比如第1-3-5节的标题是酶蛋白简要概述
    private String basic_info;//该课件简介（章节和节点没有简介）

    public String getMaterial_type() {
        return material_type;
    }

    public void setMaterial_type(String material_type) {
        this.material_type = material_type;
    }

    public boolean isIs_chapter() {
        return is_chapter;
    }

    public void setIs_chapter(boolean is_chapter) {
        this.is_chapter = is_chapter;
    }

    public boolean isIs_courseware() {
        return is_courseware;
    }

    public void setIs_courseware(boolean is_courseware) {
        this.is_courseware = is_courseware;
    }

    public boolean isIs_complete() {
        return is_complete;
    }

    public void setIs_complete(boolean is_complete) {
        this.is_complete = is_complete;
    }

    public String getSection_head_str() {
        return section_head_str;
    }

    public void setSection_head_str(String section_head_str) {
        this.section_head_str = section_head_str;
    }

    public String getSection_head_name() {
        return section_head_name;
    }

    public void setSection_head_name(String section_head_name) {
        this.section_head_name = section_head_name;
    }

    public String getSection_title_name() {
        return section_title_name;
    }

    public void setSection_title_name(String section_title_name) {
        this.section_title_name = section_title_name;
    }

    public String getBasic_info() {
        return basic_info;
    }

    public void setBasic_info(String basic_info) {
        this.basic_info = basic_info;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getFile_id() {
        return file_id;
    }

    public void setFile_id(Integer file_id) {
        this.file_id = file_id;
    }

    public String getFile_name() {
        return file_name;
    }

    public void setFile_name(String file_name) {
        this.file_name = file_name;
    }

    public Integer getFile_size() {
        return file_size;
    }

    public void setFile_size(Integer file_size) {
        this.file_size = file_size;
    }

    private String material_type;//课件类型
    private String content;//课件富文本内容
    private Integer file_id;
    private String file_name;
    private Integer file_size;

    @Override
    public String toString() {
        return "CourseNode{" +
                "is_chapter=" + is_chapter +
                ", is_courseware=" + is_courseware +
                ", is_complete=" + is_complete +
                ", chapter_id=" + chapter_id +
                ", courseware_id=" + courseware_id +
                ", section_head_str='" + section_head_str + '\'' +
                ", section_head_name='" + section_head_name + '\'' +
                ", section_title_name='" + section_title_name + '\'' +
                ", basic_info='" + basic_info + '\'' +
                ", material_type='" + material_type + '\'' +
                ", content='" + content + '\'' +
                ", file_id=" + file_id +
                ", file_name='" + file_name + '\'' +
                ", file_size=" + file_size +
                '}';
    }


}
