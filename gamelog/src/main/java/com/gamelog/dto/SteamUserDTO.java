package com.gamelog.dto;

public class SteamUserDTO {
    private String steamid;
    private String avatarfull;

    public SteamUserDTO(String steamid, String avatarfull) {
        this.steamid = steamid;
        this.avatarfull = avatarfull;
    }

    public String getSteamid() {
        return steamid;
    }

    public void setSteamid(String steamid) {
        this.steamid = steamid;
    }

    public String getAvatarfull() {
        return avatarfull;
    }

    public void setAvatarfull(String avatarfull) {
        this.avatarfull = avatarfull;
    }
}
