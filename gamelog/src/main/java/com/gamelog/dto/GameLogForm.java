package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

public class GameLogForm {
    private Long gameId;
    private GameStatusTypes gameStatus;
    private Integer rating;

    public GameLogForm(Long gameId, GameStatusTypes gameStatusType, Integer rating) {
        this.gameId = gameId;
        this.gameStatus = gameStatusType;
        this.rating = rating;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public GameStatusTypes getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}
