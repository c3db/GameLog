package com.gamelog.dto;

public class ReviewForm {
    private String review;
    private Long gameId;
    private Integer rating;

    public ReviewForm(String review, Long gameId, Integer rating) {
        this.review = review;
        this.gameId = gameId;
        this.rating = rating;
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
}
