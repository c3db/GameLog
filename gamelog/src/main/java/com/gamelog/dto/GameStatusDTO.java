package com.gamelog.dto;

import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;

import java.util.Date;

public class GameStatusDTO {
    private Long id;
    private Long userId;
    private Long gameId;
    private GameStatusTypes gameStatus;
    private Integer rating;
    private Date date;

    public GameStatusDTO(Long id, Long userId, Long gameId, GameStatusTypes gameStatus, Integer rating,Date date) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.gameStatus = gameStatus;
        this.rating = rating;
        this.date = date;
    }

    public GameStatusDTO(GameStatus gameLog) {
        this.id = gameLog.getId();
        this.userId = gameLog.getUser().getId();
        this.gameId = gameLog.getGameId();
        this.gameStatus = gameLog.getStatus();
        this.rating = gameLog.getRating().getRating();
        this.date = gameLog.getDate();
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
