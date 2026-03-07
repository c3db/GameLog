package com.gamelog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class GameDTO implements Serializable {
    private Long id;
    private String name;
    private String slug;
    private String summary;
    private String cover;
    private Long firstReleaseDate;
    private Set<Long> genres = new HashSet<>();
    private Set<Long> platforms = new HashSet<>();
    private Set<Long> involvedCompanies = new HashSet<>();
    private Set<Long> dlcs = new HashSet<>();
    private Set<Long> similarGames = new HashSet<>();

    public GameDTO() {
    }

    public GameDTO(Long id, String name, String slug, String summary, String cover,
                   Long firstReleaseDate, Set<Long> genres, Set<Long> platforms,
                   Set<Long> involvedCompanies, Set<Long> dlcs, Set<Long> similarGames) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.summary = summary;
        this.cover = cover;
        this.firstReleaseDate = firstReleaseDate;
        this.genres = genres;
        this.platforms = platforms;
        this.involvedCompanies = involvedCompanies;
        this.dlcs = dlcs;
        this.similarGames = similarGames;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public Long getFirstReleaseDate() {
        return firstReleaseDate;
    }

    public void setFirstReleaseDate(Long firstReleaseDate) {
        this.firstReleaseDate = firstReleaseDate;
    }

    public Set<Long> getGenres() {
        return genres;
    }

    public void setGenres(Set<Long> genres) {
        this.genres = genres;
    }

    public Set<Long> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(Set<Long> platforms) {
        this.platforms = platforms;
    }

    public Set<Long> getInvolvedCompanies() {
        return involvedCompanies;
    }

    public void setInvolvedCompanies(Set<Long> involvedCompanies) {
        this.involvedCompanies = involvedCompanies;
    }

    public Set<Long> getDlcs() {
        return dlcs;
    }

    public void setDlcs(Set<Long> dlcs) {
        this.dlcs = dlcs;
    }

    public Set<Long> getSimilarGames() {
        return similarGames;
    }

    public void setSimilarGames(Set<Long> similarGames) {
        this.similarGames = similarGames;
    }

    @Override
    public String toString() {
        return "GameDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", slug='" + slug + '\'' +
                ", summary='" + summary + '\'' +
                ", cover=" + cover +
                ", firstReleaseDate=" + firstReleaseDate +
                ", genres=" + genres +
                ", platforms=" + platforms +
                ", involvedCompanies=" + involvedCompanies +
                ", dlcs=" + dlcs +
                ", similarGames=" + similarGames +
                '}';
    }
}
