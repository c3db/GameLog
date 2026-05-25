package com.gamelog.dto;

public class SteamUserForm {
    private String steamid;

    public SteamUserForm(String steamid) {
        this.steamid = steamid;
    }

    public String getSteamid() {
        return steamid;
    }

    public void setSteamid(String steamid) {
        this.steamid = steamid;
    }
}
