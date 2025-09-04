package com.gamelog.model;

public class RatingForm {
    Long gameId;
    Integer rating;

    public RatingForm(Long gameId, Integer rating) {
        this.gameId = gameId;
        this.rating = rating;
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
