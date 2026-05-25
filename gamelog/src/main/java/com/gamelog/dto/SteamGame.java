package com.gamelog.dto;

import java.io.Serializable;

public class SteamGame implements Serializable {
    private String appid;

    public SteamGame(String appid) {
        this.appid = appid;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }
}
