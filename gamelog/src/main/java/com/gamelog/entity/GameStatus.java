package com.gamelog.entity;

import jakarta.persistence.*;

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

    public GameStatus(){
    }

    public GameStatus(User user, Long gameId, GameStatusTypes gameStatus){
        this.user = user;
        this.gameId = gameId;
        this.gameStatus = gameStatus;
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
}
