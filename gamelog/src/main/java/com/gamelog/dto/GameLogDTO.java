package com.gamelog.dto;

import com.gamelog.entity.GameLog;
import com.gamelog.entity.GameStatus;

public class GameLogDTO {
    private Long id;
    private Long userId;
    private Long gameId;
    private GameStatus gameStatus;

    public GameLogDTO(Long id, Long userId, Long gameId, GameStatus gameStatus) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.gameStatus = gameStatus;
    }

    public GameLogDTO(GameLog gameLog) {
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

    public GameStatus getStatus() {
        return gameStatus;
    }

    public void setStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }
}
