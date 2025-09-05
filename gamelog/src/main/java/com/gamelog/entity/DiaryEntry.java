package com.gamelog.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "diary_entries")
public class DiaryEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "diary_id", nullable = false)
    private Diary diary;
    @Column(name = "game_id")
    private Long gameId;
    @Column(name = "rating")
    private Integer rating;
    @Column(name = "date")
    private LocalDate date;

    public DiaryEntry() {
    }

    public DiaryEntry(Long gameId, Integer rating, LocalDate date) {
        this.gameId = gameId;
        this.rating = rating;
        this.date = date;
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