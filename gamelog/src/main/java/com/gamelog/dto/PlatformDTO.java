package com.gamelog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.io.Serializable;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class PlatformDTO implements Serializable {
    private Long id;
    private String abbreviation;
    private String name;
    private String slug;
    private Integer platformType;
    private Integer platformLogo;

    public PlatformDTO() {
    }

    public PlatformDTO(Long id, String abbreviation, String name, String slug, Integer platformType, Integer platformLogo) {
        this.id = id;
        this.abbreviation = abbreviation;
        this.name = name;
        this.slug = slug;
        this.platformType = platformType;
        this.platformLogo = platformLogo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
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

    public Integer getPlatformType() {
        return platformType;
    }

    public void setPlatformType(Integer platformType) {
        this.platformType = platformType;
    }

    public Integer getPlatformLogo() {
        return platformLogo;
    }

    public void setPlatformLogo(Integer platformLogo) {
        this.platformLogo = platformLogo;
    }
}
