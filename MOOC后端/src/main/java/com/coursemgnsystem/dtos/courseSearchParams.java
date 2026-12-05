package com.coursemgnsystem.dtos;

public class courseSearchParams {
    private String name;
    private boolean betweenNC; // 这个字段表示name字段是否与其他条件是AND还是OR关系
    private Integer category; //这个字段用于存储学科分类的ID
    private boolean betweenCV;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    private Long userId;
    public String getUserCategory() {
        return userCategory;
    }

    public void setUserCategory(String userCategory) {
        this.userCategory = userCategory;
    }

    private String userCategory;

    public int getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(int versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isBetweenNC() {
        return betweenNC;
    }

    public void setBetweenNC(boolean betweenNC) {
        this.betweenNC = betweenNC;
    }

    public Integer getCategory() {
        return category;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public boolean isBetweenCV() {
        return betweenCV;
    }

    public void setBetweenCV(boolean betweenCV) {
        this.betweenCV = betweenCV;
    }

    public String getCoursecode() {
        return coursecode;
    }

    public void setCoursecode(String coursecode) {
        this.coursecode = coursecode;
    }

    public boolean isBetweenVC() {
        return betweenVC;
    }

    public void setBetweenVC(boolean betweenVC) {
        this.betweenVC = betweenVC;
    }

    public boolean isBetweenCP() {
        return betweenCP;
    }

    public void setBetweenCP(boolean betweenCP) {
        this.betweenCP = betweenCP;
    }

    public String getPublishstatus() {
        return publishstatus;
    }

    public void setPublishstatus(String publishstatus) {
        this.publishstatus = publishstatus;
    }

    private int versionNumber;
    private boolean betweenVC;
    private String coursecode;
    private boolean betweenCP;
    private String publishstatus;
    private Integer offset;



    private boolean onlyCollected;
    private boolean onlyLiked;
    private boolean onlyViewed;
    private boolean onlyCreated;

    public boolean isOnlyRated() {
        return onlyRated;
    }

    public void setOnlyRated(boolean onlyRated) {
        this.onlyRated = onlyRated;
    }

    public boolean isOnlyCollected() {
        return onlyCollected;
    }

    public void setOnlyCollected(boolean onlyCollected) {
        this.onlyCollected = onlyCollected;
    }

    public boolean isOnlyLiked() {
        return onlyLiked;
    }

    public void setOnlyLiked(boolean onlyLiked) {
        this.onlyLiked = onlyLiked;
    }

    public boolean isOnlyViewed() {
        return onlyViewed;
    }

    public void setOnlyViewed(boolean onlyViewed) {
        this.onlyViewed = onlyViewed;
    }

    public boolean isOnlyCreated() {
        return onlyCreated;
    }

    public void setOnlyCreated(boolean onlyCreated) {
        this.onlyCreated = onlyCreated;
    }

    public boolean isOnlyCommented() {
        return onlyCommented;
    }

    public void setOnlyCommented(boolean onlyCommented) {
        this.onlyCommented = onlyCommented;
    }

    public boolean isHasBehaviorFilter() {
        return hasBehaviorFilter;
    }

    public void setHasBehaviorFilter(boolean hasBehaviorFilter) {
        this.hasBehaviorFilter = hasBehaviorFilter;
    }

    private boolean onlyRated;
    private boolean onlyCommented;

    private boolean hasBehaviorFilter;


    public Integer getPagesize() {
        return pagesize;
    }

    public void setPagesize(Integer pagesize) {
        this.pagesize = pagesize;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    private Integer pagesize;

    @Override
    public String toString() {
        return "courseSearchParams{" +
                "userId='"+userId+'\''+
                "name='" + name + '\'' +
                ", betweenNC=" + betweenNC +
                ", category=" + category +
                ", betweenCV=" + betweenCV +
                ", userCategory='" + userCategory + '\'' +
                ", versionNumber=" + versionNumber +
                ", coursecode='" + coursecode + '\'' +
                ", betweenVC=" + betweenVC +
                ", betweenCP=" + betweenCP +
                ", publishstatus='" + publishstatus + '\'' +
                ", offset=" + offset +
                ", pagesize=" + pagesize +
                ", onlyCollected=" + onlyCollected +
                ", onlyLiked=" + onlyLiked +
                ", onlyViewed=" + onlyViewed +
                ", onlyCreated=" + onlyCreated +
                ", onlyRated=" + onlyRated +
                ", onlyCommented=" + onlyCommented +
                ", hasBehaviorFilter=" + hasBehaviorFilter +
                '}';
    }


}
