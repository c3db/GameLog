package com.gamelog.dto;

import java.time.LocalDate;

public class ReviewForm {
    private String review;
    private Long gameId;
    private Integer rating;
    private LocalDate date;

    public ReviewForm(String review, Long gameId, Integer rating, LocalDate date) {
        this.review = review;
        this.gameId = gameId;
        this.rating = rating;
        this.date = date;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
