package com.gamelog.entity;

import com.gamelog.dto.ReviewForm;
import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "game_id")
    private Long gameId;
    @Column(name = "review")
    private String review;

    public Review() {
    }

    public Review(User user, Long gameId, String review) {
        this.user = user;
        this.gameId = gameId;
        this.review = review;
    }

    public Review(ReviewForm reviewDTO, User user) {
        this.user = user;
        this.gameId = reviewDTO.getGameId();
        this.review = reviewDTO.getReview();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    @Override
    public String toString() {
        return "Review{" +
                "id=" + id +
                ", user=" + user +
                ", gameId=" + gameId +
                ", review='" + review + '\'' +
                '}';
    }
}
