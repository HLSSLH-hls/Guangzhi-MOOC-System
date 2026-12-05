package com.coursemgnsystem.dtos;

import java.util.List;

public class MetricRankingResponse {
    private List<CourseMetricDTO> likes;

    public List<CourseMetricDTO> getFavorites() {
        return favorites;
    }

    public void setFavorites(List<CourseMetricDTO> favorites) {
        this.favorites = favorites;
    }

    public List<CourseMetricDTO> getLikes() {
        return likes;
    }

    public void setLikes(List<CourseMetricDTO> likes) {
        this.likes = likes;
    }

    public List<CourseMetricDTO> getRatings() {
        return ratings;
    }

    public void setRatings(List<CourseMetricDTO> ratings) {
        this.ratings = ratings;
    }

    private List<CourseMetricDTO> favorites;
    private List<CourseMetricDTO> ratings;

    public List<CourseMetricDTO> getViews() {
        return views;
    }

    public void setViews(List<CourseMetricDTO> views) {
        this.views = views;
    }

    private List<CourseMetricDTO> views;
}