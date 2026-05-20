package com.gamelog.entity;

import com.gamelog.exception.InvalidRating;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "ratings")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "game_id")
    private Long gameId;
    @Column(name = "rating")
    private Integer rating;
    @OneToOne
    @JoinColumn(name = "played_game_id", unique = true)
    private GameStatus gameStatus;
    @Column(name = "date")
    private Date date;

    public Rating() {
    }

    public Rating(Long gameId, int rating, GameStatus gameStatus) {
        this.gameId = gameId;
        this.setRating(rating);
        this.gameStatus = gameStatus;
        this.date = new Date();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
