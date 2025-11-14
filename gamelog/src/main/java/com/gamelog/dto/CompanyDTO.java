package com.gamelog.dto;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CompanyDTO implements Serializable {
    private Long id;
    private Integer country;
    private String description;
    private Set<Long> developed = new HashSet<>();
    private Long logo;
    private String name;
    private String slug;
    private Long startDate;

    public CompanyDTO() {
    }

    public CompanyDTO(Long id, Integer country, String description, Set<Long> developed,
                      Long logo, String name, String slug, Long startDate) {
        this.id = id;
        this.country = country;
        this.description = description;
        this.developed = developed;
        this.logo = logo;
        this.name = name;
        this.slug = slug;
        this.startDate = startDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCountry() {
        return country;
    }

    public void setCountry(Integer country) {
        this.country = country;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Set<Long> getDeveloped() {
        return developed;
    }

    public void setDeveloped(Set<Long> developed) {
        this.developed = developed;
    }

    public Long getLogo() {
        return logo;
    }

    public void setLogo(Long logo) {
        this.logo = logo;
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

    public Long getStartDate() {
        return startDate;
    }

    public void setStartDate(Long startDate) {
        this.startDate = startDate;
    }
}
