package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

public class GameStatusForm {
    private Long gameId;
    private GameStatusTypes gameStatus;
    private Integer rating;

    public GameStatusForm(Long gameId, GameStatusTypes gameStatus, Integer rating) {
        this.gameId = gameId;
        this.gameStatus = gameStatus;
        this.rating = rating;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public GameStatusTypes getStatus() {
        return gameStatus;
    }

    public void setStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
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