package com.gamelog.entity;

import com.gamelog.dto.GameStatusForm;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Date;

@Entity
@Table(name = "played_games")
public class GameStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    @Column(name = "game_id", nullable = false)
    private Long gameId;
    @Column(name = "status", nullable = false)
    private GameStatusTypes gameStatus;
    @OneToOne(mappedBy = "gameStatus",  cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Rating rating;
    @Column(name = "date", nullable = false)
    private Date date;

    public GameStatus(){
    }

    public GameStatus(User user, GameStatusForm gameStatusForm){
        this.user = user;
        this.gameId = gameStatusForm.getGameId();
        this.gameStatus = gameStatusForm.getGameStatus();
        this.rating = new Rating(gameStatusForm.getGameId(), gameStatusForm.getRating(), this);
        this.date = new Date();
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

    public GameStatusTypes getStatus() {
        return gameStatus;
    }

    public void setStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public GameStatusTypes getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Rating getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating.setRating(rating);
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
