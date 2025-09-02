package com.gamelog.model;

import com.gamelog.entity.*;
import jakarta.persistence.*;

import java.util.Set;

public class UserInfo {
    private Long id;
    private String username;
    private Set<Role> roles;
    private Set<Rating> ratings;
    private Set<Review> reviews;
    private Diary diary;

    public UserInfo(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.roles = user.getRoles();
        this.ratings = user.getRatings();
        this.reviews = user.getReviews();
        this.diary = user.getDiary();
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

    public Set<Rating> getRatings() {
        return ratings;
    }

    public void setRatings(Set<Rating> ratings) {
        this.ratings = ratings;
    }

    public Set<Review> getReviews() {
        return reviews;
    }

    public void setReviews(Set<Review> reviews) {
        this.reviews = reviews;
    }

    public Diary getDiary() {
        return diary;
    }

    public void setDiary(Diary diary) {
        this.diary = diary;
    }
}
