package com.gamelog.dto;

import com.gamelog.entity.Review;

import java.time.LocalDate;
import java.util.Date;

public class ReviewDTO {
    private Long id;
    private String review;
    private Long gameId;
    private Long userId;
    private Integer rating;
    private Date date;

    public ReviewDTO(Long id, Long userId, String review, Long gameId, Integer rating, Date date) {
        this.id = id;
        this.userId = userId;
        this.review = review;
        this.gameId = gameId;
        this.rating = rating;
        this.date = date;
    }

    public ReviewDTO(Review review){
        this.id = review.getId();
        this.review = review.getReview();
        this.gameId = review.getGameId();
        this.userId = review.getUser().getId();
        this.rating = review.getRating();
        this.date = review.getDate();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
