package com.gamelog.entity;

import com.gamelog.dto.DiaryEntryForm;
import com.gamelog.exception.InvalidRating;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "diary_entries")
public class DiaryEntry {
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
    @Column(name = "game_status")
    private GameStatusTypes gameStatus;
    @Column(name = "date")
    private LocalDate date;

    public DiaryEntry() {
    }

    public DiaryEntry(User user, Long gameId, Integer rating, GameStatusTypes gameStatus, LocalDate date) {
        this.user = user;
        this.gameId = gameId;
        this.rating = rating;
        this.gameStatus = gameStatus;
        this.date = date;
    }

    public DiaryEntry(DiaryEntryForm diaryEntryForm, User user){
        this.user = user;
        this.gameId = diaryEntryForm.getGameId();
        this.gameStatus = diaryEntryForm.getGameStatus();
        this.setRating(diaryEntryForm.getRating());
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

    public Integer getRating() {
        return rating;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public void setRating(Integer rating) {
        if ((rating <= 0) || (rating > 5)) {
            throw new InvalidRating();
        }
        this.rating = rating;
    }

    public GameStatusTypes getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatusTypes gameStatus) {
        this.gameStatus = gameStatus;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}