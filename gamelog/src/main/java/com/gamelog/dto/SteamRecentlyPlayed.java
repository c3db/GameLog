package com.gamelog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class SteamRecentlyPlayed implements Serializable {
    private Integer totalCount;
    private List<SteamGame> games = new ArrayList<>();

    public SteamRecentlyPlayed(Integer totalCount, List<SteamGame> games) {
        this.totalCount = totalCount;
        this.games = games;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public List<SteamGame> getGames() {
        return games;
    }

    public void setGames(List<SteamGame> games) {
        this.games = games;
    }
}
