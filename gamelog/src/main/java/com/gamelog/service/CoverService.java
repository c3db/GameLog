package com.gamelog.service;

import com.gamelog.dto.CoverDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Objects;
import java.util.Set;

import static java.util.Arrays.stream;

@Service
public class CoverService{
    @Autowired
    private OAuthService oAuthService;
    @Value("${client_id}")
    private String clientId;
    private final RestClient restClient;
    private final String fields = "fields id, game, image_id;\n";

    public CoverService(RestClient.Builder builder){
        this.restClient = builder.baseUrl("https://api.igdb.com/v4/covers").build();
    }

    @Cacheable(value = "covers", key = "#id")
    public CoverDTO searchById(String id){
        return Objects.requireNonNull(this.restClient.post().body(fields + "where id = " + id + ";")
                        .header("Client-ID", clientId)
                        .header("Authorization", "Bearer " + oAuthService.getToken())
                        .retrieve().body(new ParameterizedTypeReference<Set<CoverDTO>>() {
                        }))
                .stream().findFirst()
                .orElse(null);
    }

    @Cacheable(value = "covers", key = "#id")
    public CoverDTO searchByGame(Long id){
        return Objects.requireNonNull(this.restClient.post().body(fields + "where game = " + id + ";")
                        .header("Client-ID", clientId)
                        .header("Authorization", "Bearer " + oAuthService.getToken())
                        .retrieve().body(new ParameterizedTypeReference<Set<CoverDTO>>() {
                        }))
                .stream().findFirst()
                .orElse(null);
    }

}
