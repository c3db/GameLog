package com.gamelog.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "username", unique = true)
  private String username;
  @Column(name = "password")
  private String password;
  @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  private Set<Role> roles = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<Rating> ratings = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<Review> reviews = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<DiaryEntry> diaryEntries = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<GameStatus> playedGames = new HashSet<>();

  public User() {
  }

  public User(Long id, String username, String password, Set<Role> roles, Set<Rating> ratings, Set<Review> reviews,
      Set<DiaryEntry> diaryEntries, Set<GameStatus> playedGames) {
    this.id = id;
    this.username = username;
    this.password = password;
    this.roles = roles;
    this.ratings = ratings;
    this.reviews = reviews;
    this.diaryEntries = diaryEntries;
    this.playedGames = playedGames;
  }

  public Boolean isAdmin() {
    return this.roles.contains(new Role("ADMIN"));
  }

  public void addRoleToUser(Role role) {
    roles.add(role);
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public Set<Role> getRoles() {
    return roles;
  }

  public void setRoles(Set<Role> roles) {
    this.roles = roles;
  }

  public Set<Rating> getRatings() {
    return ratings;
  }

  public void setRatings(Set<Rating> ratings) {
    this.ratings = ratings;
  }

  public Set<Review> getReviews() {
    return reviews;
  }

  public void setReviews(Set<Review> reviews) {
    this.reviews = reviews;
  }

  public Set<DiaryEntry> getDiaryEntries() {
    return diaryEntries;
  }

  public void setDiaryEntries(Set<DiaryEntry> diaryEntries) {
    this.diaryEntries = diaryEntries;
  }

  public Set<GameStatus> getPlayedGames() {
    return playedGames;
  }

  public void setPlayedGames(Set<GameStatus> playedGames) {
    this.playedGames = playedGames;
  }
}
