package com.gamelog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.io.Serializable;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PopularGamesDTO implements Serializable {
    private Long gameId;
    private int popularityType;
    private Double value;

    public PopularGamesDTO(Long gameId, int popularityType, Double value) {
        this.gameId = gameId;
        this.popularityType = popularityType;
        this.value = value;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public int getPopularityType() {
        return popularityType;
    }

    public void setPopularityType(int popularityType) {
        this.popularityType = popularityType;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
}
