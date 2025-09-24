package com.gamelog.dto;

import com.gamelog.entity.Review;
import com.gamelog.entity.User;

public class ReviewDTO {
    private Long id;
    private String review;
    private Long gameId;
    private UserInfoDTO user;

    public ReviewDTO(Long id, User user, String review, Long gameId) {
        this.id = id;
        this.review = review;
        this.gameId = gameId;
        this.user = new UserInfoDTO(user);
    }

    public ReviewDTO(Review review){
        this.id = review.getId();
        this.review = review.getReview();
        this.gameId = review.getGameId();
        this.user = new UserInfoDTO(review.getUser());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public UserInfoDTO getUser() {
        return user;
    }

    public void setUser(UserInfoDTO user) {
        this.user = user;
    }

}
