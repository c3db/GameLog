package com.gamelog.dto;

import java.io.Serializable;

public class InvolvedCompanyDTO implements Serializable {
    private Long id;
    private Long company;
    private Boolean developer;
    private Long game;
    private Boolean porting;
    private Boolean publisher;
    private Boolean supporting;

    public InvolvedCompanyDTO() {
    }

    public InvolvedCompanyDTO(Long id, Long company, Boolean developer, Long game,
                              Boolean porting, Boolean publisher, Boolean supporting) {
        this.id = id;
        this.company = company;
        this.developer = developer;
        this.game = game;
        this.porting = porting;
        this.publisher = publisher;
        this.supporting = supporting;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCompany() {
        return company;
    }

    public void setCompany(Long company) {
        this.company = company;
    }

    public Boolean getDeveloper() {
        return developer;
    }

    public void setDeveloper(Boolean developer) {
        this.developer = developer;
    }

    public Long getGame() {
        return game;
    }

    public void setGame(Long game) {
        this.game = game;
    }

    public Boolean getPorting() {
        return porting;
    }

    public void setPorting(Boolean porting) {
        this.porting = porting;
    }

    public Boolean getPublisher() {
        return publisher;
    }

    public void setPublisher(Boolean publisher) {
        this.publisher = publisher;
    }

    public Boolean getSupporting() {
        return supporting;
    }

    public void setSupporting(Boolean supporting) {
        this.supporting = supporting;
    }
}