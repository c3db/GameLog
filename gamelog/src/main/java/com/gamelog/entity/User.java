package com.gamelog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(name = "username", unique = true)
  @NotBlank
  private String username;
  @Column(name = "password")
  @NotBlank
  @Size(min = 8)
  private String password;
  @Column(name = "steamId")
  private String steamId;
  @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
  private Set<Role> roles = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<Review> reviews = new HashSet<>();
  @OneToMany(mappedBy = "id")
  private Set<GameStatus> playedGames = new HashSet<>();

  public User() {
  }

  public User(Long id, String username, String password, String steamId, Set<Role> roles, Set<Review> reviews,
              Set<GameStatus> playedGames) {
    this.id = id;
    this.username = username;
    this.password = password;
    this.steamId = steamId;
    this.roles = roles;
    this.reviews = reviews;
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

  public String getSteamId() {
    return steamId;
  }

  public void setSteamId(String steamId) {
    this.steamId = steamId;
  }

  public Set<Role> getRoles() {
    return roles;
  }

  public void setRoles(Set<Role> roles) {
    this.roles = roles;
  }

  public Set<Review> getReviews() {
    return reviews;
  }

  public void setReviews(Set<Review> reviews) {
    this.reviews = reviews;
  }

  public Set<GameStatus> getPlayedGames() {
    return playedGames;
  }

  public void setPlayedGames(Set<GameStatus> playedGames) {
    this.playedGames = playedGames;
  }
}
