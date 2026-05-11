package com.gamelog.entity;

import com.gamelog.dto.ReviewForm;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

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
    @Column(name = "rating", nullable = true)
    private Integer rating;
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

    public Review(User user, Long gameId, String review, Integer rating, LocalDate date) {
        this.user = user;
        this.gameId = gameId;
        this.review = review;
        if(rating > 5 || rating < 0){
            this.rating = 0;
        }else{
            this.rating = rating;
        }
        this.date = date;
    }

    public Review(ReviewForm reviewForm, User user) {
        this.user = user;
        this.gameId = reviewForm.getGameId();
        this.review = reviewForm.getReview();
        this.rating = reviewForm.getRating();
        if(reviewForm.getDate() == null){
            this.date = LocalDate.now();
        }else{
            this.date = reviewForm.getDate();
        }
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

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
