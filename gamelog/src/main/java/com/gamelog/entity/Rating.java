package com.gamelog.entity;

import com.gamelog.exception.InvalidRating;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Value;

@Entity
@Table(name = "ratings")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JoinColumn(name = "user_id", nullable = false)
    private Long userId;
    @Column(name = "game_id")
    private Long gameId;
    @Column(name = "rating")
    private Integer rating;

    public Rating() {
    }

    public Rating(Long userId, Long gameId, int rating) {
        this.userId = userId;
        this.gameId = gameId;
        this.setRating(rating);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long user) {
        this.userId = user;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        if ((rating < 0) || (rating > 5)) {
            throw new InvalidRating();
        }
        this.rating = rating;
    }
}
