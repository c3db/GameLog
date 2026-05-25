package com.gamelog.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Players implements Serializable {
    private List<SteamUserDTO> players = new ArrayList<>();

    public Players(List<SteamUserDTO> players) {
        this.players = players;
    }

    public List<SteamUserDTO> getPlayers() {
        return players;
    }

    public void setPlayers(List<SteamUserDTO> players) {
        this.players = players;
    }
}
