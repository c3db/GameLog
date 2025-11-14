package com.gamelog.dto;

public class DiaryEntryForm {
    private Long gameId;
    private Integer rating;

    public DiaryEntryForm() {
    }

    public DiaryEntryForm(Long gameId, Integer rating) {
        this.gameId = gameId;
        this.rating = rating;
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
}
