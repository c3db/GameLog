package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

public class GameLogDTO {
    private Long id;
    private Long gameId;
    private GameStatusTypes gameStatusType;
    private Integer rating;

    public GameLogDTO(Long id, Long gameId, GameStatusTypes gameStatusType, Integer rating) {
        this.id = id;
        this.gameId = gameId;
        this.gameStatusType = gameStatusType;
        this.rating = rating;
    }

    public GameStatusTypes getGameStatusType() {
        return gameStatusType;
    }

    public void setGameStatusType(GameStatusTypes gameStatusType) {
        this.gameStatusType = gameStatusType;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getId() {
        return id;
    }
}
