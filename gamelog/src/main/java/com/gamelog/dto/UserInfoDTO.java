package com.gamelog.dto;

import com.gamelog.entity.*;

import java.util.Set;
import java.util.stream.Collectors;

public class UserInfoDTO {
    private Long id;
    private String username;
    private Set<Role> roles;
    private Set<ReviewDTO> reviews;
    private Set<DiaryEntryDTO> diaryEntries;

    public UserInfoDTO(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.roles = user.getRoles();
        this.reviews = user.getReviews().stream().map(ReviewDTO::new).collect(Collectors.toSet());
        this.diaryEntries = user.getDiaryEntries().stream().map(DiaryEntryDTO::new).collect(Collectors.toSet());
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

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Set<ReviewDTO> getReviews() {
        return reviews;
    }

    public void setReviews(Set<ReviewDTO> reviews) {
        this.reviews = reviews;
    }

    public Set<DiaryEntryDTO> getDiaryEntries() {
        return diaryEntries;
    }

    public void setDiaryEntries(Set<DiaryEntryDTO> diaryEntries) {
        this.diaryEntries = diaryEntries;
    }
}
