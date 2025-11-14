package com.gamelog.dto;

import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;

public class GameStatusDTO {
    private Long id;
    private Long userId;
    private Long gameId;
    private GameStatusTypes gameStatus;

    public GameStatusDTO(Long id, Long userId, Long gameId, GameStatusTypes gameStatus) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.gameStatus = gameStatus;
    }

    public GameStatusDTO(GameStatus gameLog) {
        this.id = gameLog.getId();
        this.userId = gameLog.getUser().getId();
        this.gameId = gameLog.getGameId();
        this.gameStatus = gameLog.getStatus();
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

    public GameStatusTypes getStatus() {
        return gameStatus;
    }

    public void setStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }
}
