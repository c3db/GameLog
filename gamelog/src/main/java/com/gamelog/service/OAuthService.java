package com.gamelog.service;

import com.gamelog.dto.TokenDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;

@Service
public class OAuthService {
    @Value("${client_id}")
    private String clientId;
    @Value("${client_secret}")
    private String clientSecret;
    private final RestClient restClient;

    private static final int secondsInDay = 86400;

    private TokenDTO tokenDTO;
    private LocalDate expirationDate;

    public OAuthService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://id.twitch.tv/oauth2").build();
    }

    @Cacheable(value = "tokenCache")
    public String getToken() {
        if(tokenDTO == null || expirationDate.isBefore(LocalDate.now())){
            login();
        }
        return tokenDTO.getAccessToken();
    }

    @CacheEvict(value = "tokenCache")
    private void login(){
        tokenDTO = this.restClient.post().uri("/token?client_id={client_id}&" +
                "client_secret={client_secret}&grant_type=client_credentials", clientId, clientSecret)
                .retrieve().body(TokenDTO.class);
        expirationDate = LocalDate.now().plusDays(tokenDTO.getExpiresIn() / secondsInDay);
    }
}
