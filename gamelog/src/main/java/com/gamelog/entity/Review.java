package com.gamelog.entity;

import com.gamelog.dto.ReviewForm;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "reviews")
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "game_id", nullable = false)
    private Long gameId;
    @Column(name = "review", nullable = false)
    private String review;
    @Column(name = "date", nullable = false)
    private LocalDate date;

    public Review() {
    }

    public Review(User user, Long gameId, String review) {
        this.user = user;
        this.gameId = gameId;
        this.review = review;
        this.date = LocalDate.now();
    }

    public Review(ReviewForm reviewForm, User user) {
        this.user = user;
        this.gameId = reviewForm.getGameId();
        this.review = reviewForm.getReview();
        this.date = LocalDate.now();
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
