package com.gamelog.dto;

import com.gamelog.entity.DiaryEntry;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;

import java.time.LocalDate;

public class DiaryEntryDTO {
    private Long id;
    private Long userId;
    private Long gameId;
    private Integer rating;
    private GameStatusTypes gameStatus;
    private LocalDate date;

    public DiaryEntryDTO(Long id, Long userId, Long gameId, Integer rating, GameStatusTypes gameStatus, LocalDate date) {
        this.id = id;
        this.userId = userId;
        this.gameId = gameId;
        this.rating = rating;
        this.gameStatus = gameStatus;
        this.date = date;
    }

    public DiaryEntryDTO(DiaryEntry entry) {
        this.id = entry.getId();
        this.userId = entry.getUser().getId();
        this.gameId = entry.getGameId();
        this.rating = entry.getRating();
        this.gameStatus = entry.getGameStatus();
        this.date = entry.getDate();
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

    public GameStatusTypes getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}