package com.gamelog.service;

import com.gamelog.dto.GameDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Set;

@Service
public class GameService {
    @Autowired
    private OAuthService oAuthService;
    @Value("${client_id}")
    private String clientId;
    private final RestClient restClient;
    private final String fields = "fields id, name, slug, summary, cover, first_release_date, artworks," +
            " genres, platforms, involved_companies, dlcs, similar_games;\n";

    public GameService(RestClient.Builder builder){
        this.restClient = builder.baseUrl("https://api.igdb.com/v4/games").build();
    }

    public Set<GameDTO> searchByName(String name, int limit){
        return this.restClient.post().body(fields + "search \"" + name + "\";\nlimit " + limit + ";")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + oAuthService.getToken())
                .retrieve().body(new ParameterizedTypeReference<>() {});
    }

    @Cacheable(value = "games", key = "#id")
    public Set<GameDTO> searchById(Long id){
        return this.restClient.post().body(fields + "where id = " + id + ";")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + oAuthService.getToken())
                .retrieve().body(new ParameterizedTypeReference<>() {});
    }
}
