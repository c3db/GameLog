package com.gamelog.dto;

import com.gamelog.entity.Rating;

public class RatingDTO {
    private Long id;
    private Long userId;
    private Long gameId;
    private Integer rating;

    public RatingDTO(Long id, Long userId, Long gameId, Integer rating) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.rating = rating;
    }

    public RatingDTO(Rating rating) {
        this.id = rating.getId();
        this.userId = rating.getUser().getId();
        this.gameId = rating.getGameId();
        this.rating = rating.getRating();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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
