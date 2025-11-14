package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

public class GameStatusForm {
    private Long gameId;
    private GameStatusTypes gameStatus;

    public GameStatusForm(Long gameId, GameStatusTypes gameStatus) {
        this.gameId = gameId;
        this.gameStatus = gameStatus;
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
}