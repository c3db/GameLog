package com.gamelog.dto;

public class ReviewForm {
    private String review;
    private Long gameId;

    public ReviewForm(String review, Long gameId) {
        this.review = review;
        this.gameId = gameId;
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
}
