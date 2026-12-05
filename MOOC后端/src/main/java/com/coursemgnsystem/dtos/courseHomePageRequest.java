package com.coursemgnsystem.dtos;

public class courseHomePageRequest {
    private String searchName;
    private int category;
    private int versionNumber;
    private int offset;
    private int pagesize;
    private String sortCode;

    // Getters and Setters
    public String getSearchName() {
        return searchName;
    }
    public void setSearchName(String searchName) {
        this.searchName = searchName;
    }

    public int getCategory() {
        return category;
    }
    public void setCategory(int category) {
        this.category = category;
    }

    public int getVersionNumber() {
        return versionNumber;
    }
    public void setVersionNumber(int versionNumber) {
        this.versionNumber = versionNumber;
    }

    public int getOffset() {
        return offset;
    }
    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getPagesize() {
        return pagesize;
    }
    public void setPagesize(int pagesize) {
        this.pagesize = pagesize;
    }

    public String getSortCode() {
        return sortCode;
    }
    public void setSortCode(String sortCode) {
        this.sortCode = sortCode;
    }

    @Override
    public String toString() {
        return "CourseHomePageRequest{" +
                "searchName='" + searchName + '\'' +
                ", category=" + category +
                ", versionNumber=" + versionNumber +
                ", offset=" + offset +
                ", pagesize=" + pagesize +
                ", sortCode='" + sortCode + '\'' +
                '}';
    }
}
