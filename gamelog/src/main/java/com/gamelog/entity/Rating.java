package com.gamelog.entity;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Value;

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
    private Long game_id;
    @Column(name = "rating")
    private Integer rating;
    @Value("${ratingMaxValue}")
    private static int maxRating;

    public Rating() {
    }

    public Rating(User user, Long game_id, int rating) {
        this.user = user;
        this.game_id = game_id;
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

    public Long getGame_id() {
        return game_id;
    }

    public void setGame_id(Long game_id) {
        this.game_id = game_id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 0 || rating > maxRating) {
            this.rating = null;
            return;
        }
        this.rating = rating;
    }
}
