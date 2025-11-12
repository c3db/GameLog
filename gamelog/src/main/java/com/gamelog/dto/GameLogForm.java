package com.gamelog.dto;

import com.gamelog.entity.GameStatus;

public class GameLogForm {
    private Long gameId;
    private GameStatus gameStatus;

    public GameLogForm(Long gameId, GameStatus gameStatus) {
        this.gameId = gameId;
        this.gameStatus = gameStatus;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public GameStatus getStatus() {
        return gameStatus;
    }

    public void setStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
}