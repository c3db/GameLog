package com.gamelog.dto;

public class TopGamesSinceDTO {
    private Long gameId;
    private Integer noRatings;

    public TopGamesSinceDTO(){

    }

    public TopGamesSinceDTO(Long gameId, Integer noRatings) {
        this.gameId = gameId;
        this.noRatings = noRatings;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Integer getNoRatings() {
        return noRatings;
    }

    public void setNoRatings(Integer noRatings) {
        this.noRatings = noRatings;
    }
}
