package com.gamelog.dto;

import com.gamelog.entity.*;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class UserInfoDTO {
    private Long id;
    private String username;
    private String steamid;
    private Set<Role> roles;

    public UserInfoDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.steamid = user.getSteamId();
        this.roles = user.getRoles();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSteamid() {
        return steamid;
    }

    public void setSteamid(String steamid) {
        this.steamid = steamid;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
