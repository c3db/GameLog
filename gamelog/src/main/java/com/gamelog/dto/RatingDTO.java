package com.gamelog.dto;

import com.gamelog.entity.Rating;
import com.gamelog.entity.Review;
import com.gamelog.entity.User;

public class RatingDTO {
    private Long id;
    private UserInfoDTO user;
    private Long gameId;
    private Integer rating;

    public RatingDTO(Long id, User user, Long gameId, Integer rating) {
        this.id = id;
        this.user = new UserInfoDTO(user);
        this.gameId = gameId;
        this.rating = rating;
    }

    public RatingDTO(Rating rating) {
        this.id = rating.getId();
        this.user = new UserInfoDTO(rating.getUser());
        this.gameId = rating.getGameId();
        this.rating = rating.getRating();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserInfoDTO getUser() {
        return user;
    }

    public void setUser(UserInfoDTO user) {
        this.user = user;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }
}
