package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

import java.util.Date;

public class DiaryEntryForm {
    private Long gameId;
    private Integer rating;
    private GameStatusTypes gameStatus;
    private Date date;

    public DiaryEntryForm() {
    }

    public DiaryEntryForm(Long gameId, Integer rating, GameStatusTypes gameStatus, Date date) {
        this.gameId = gameId;
        this.rating = rating;
        this.gameStatus = gameStatus;
        this.date = date;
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

    public GameStatusTypes getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
