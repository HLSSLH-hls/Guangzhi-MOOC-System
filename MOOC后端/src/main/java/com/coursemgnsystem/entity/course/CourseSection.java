package com.coursemgnsystem.entity.course;

import javax.persistence.*;


@Table(name = "courseware_index")
public class CourseSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int section_id;

    @Column(name = "course_version_id")
    private int courseId;

    @Column(name = "chapter_level1")
    private int chapterLevel1;//从1开始计数

    @Column(name = "chapter_level2")
    private Integer chapterLevel2;

    @Column(name = "chapter_level3")
    private Integer chapterLevel3;

    @Column(name = "chapter_level4")
    private Integer chapterLevel4;

    @Column(name = "courseware_id")
    private Integer coursewareId;

    public int getAt_level() {
        return at_level;
    }

    public void setAt_level(int at_level) {
        this.at_level = at_level;
    }

    @Column(name = "at_level")
    private int at_level;

    public boolean isCourseware() {
        return isCourseware;
    }

    public void setCourseware(boolean courseware) {
        isCourseware = courseware;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "is_courseware", nullable = false)
    private boolean isCourseware;

    @Column(name = "title")
    private String title;

    public int getSection_id() {
        return section_id;
    }

    public void setSection_id(int section_id) {
        this.section_id = section_id;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getChapterLevel1() {
        return chapterLevel1;
    }

    public void setChapterLevel1(int chapterLevel1) {
        this.chapterLevel1 = chapterLevel1;
    }

    public Integer getChapterLevel2() {
        return chapterLevel2;
    }

    public void setChapterLevel2(Integer chapterLevel2) {
        this.chapterLevel2 = chapterLevel2;
    }

    public Integer getChapterLevel4() {
        return chapterLevel4;
    }

    public void setChapterLevel4(Integer chapterLevel4) {
        this.chapterLevel4 = chapterLevel4;
    }

    public Integer getChapterLevel3() {
        return chapterLevel3;
    }

    public void setChapterLevel3(Integer chapterLevel3) {
        this.chapterLevel3 = chapterLevel3;
    }

    public Integer getCoursewareId() {
        return coursewareId;
    }

    public void setCoursewareId(int coursewareId) {
        this.coursewareId = coursewareId;
    }
}
