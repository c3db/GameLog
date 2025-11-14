package com.gamelog.entity;

import com.gamelog.exception.InvalidRating;
import jakarta.persistence.*;

@Entity
@Table(name = "ratings")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "game_id")
    private Long gameId;
    @Column(name = "rating")
    private Integer rating;

    public Rating() {
    }

    public Rating(User user, Long gameId, int rating) {
        this.user = user;
        this.gameId = gameId;
        this.setRating(rating);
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

    public int getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        if ((rating <= 0) || (rating > 5)) {
            throw new InvalidRating();
        }
        this.rating = rating;
    }
}
