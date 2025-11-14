package com.gamelog.dto;

import com.gamelog.entity.GameStatusTypes;

public class GameLogDTO {
    private GameStatusTypes gameStatusType;
    private Integer rating;

    public GameLogDTO(GameStatusTypes gameStatusType, Integer rating) {
        this.gameStatusType = gameStatusType;
        this.rating = rating;
    }

    public GameStatusTypes getGameStatusType() {
        return gameStatusType;
    }

    public void setGameStatusType(GameStatusTypes gameStatusType) {
        this.gameStatusType = gameStatusType;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}
