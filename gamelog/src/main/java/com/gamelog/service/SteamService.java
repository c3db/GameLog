package com.gamelog.service;

import com.gamelog.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class SteamService {
    @Value("${steam_key}")
    private String steamKey;
    @Autowired
    private OAuthService oAuthService;
    @Value("${client_id}")
    private String clientId;
    private final RestClient restClient;

    public SteamService(RestClient.Builder builder){
        this.restClient = builder.baseUrl("https://api.steampowered.com").build();
    }


    public SteamResponse<SteamRecentlyPlayed> getRecentGames(String steamId){
        if (steamId == null || steamId.isBlank()) {
            throw new IllegalArgumentException("steamId cannot be null or empty");
        }

        return this.restClient.get().uri(uriBuilder -> uriBuilder
                .path("/IPlayerService/GetRecentlyPlayedGames/v0001")
                        .queryParam("key", steamKey)
                        .queryParam("steamid", steamId)
                        .queryParam("format", "json")
                .build())
                .retrieve()
                .body(new ParameterizedTypeReference<SteamResponse<SteamRecentlyPlayed>>() {});
    }


    public SteamResponse<Players> getSteamUser(String steamid){
         return this.restClient.get().uri(uriBuilder -> uriBuilder
                .path("/ISteamUser/GetPlayerSummaries/v0002")
                .queryParam("key", steamKey)
                .queryParam("steamids", steamid)
                .build())
                .retrieve()
                .body(new ParameterizedTypeReference<SteamResponse<Players>>() {
                });
    }

}
