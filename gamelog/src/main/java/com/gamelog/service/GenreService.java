package com.gamelog.service;

import com.gamelog.dto.GenreDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Set;

@Service
public class GenreService {
    @Autowired
    private OAuthService oAuthService;
    @Value("${client_id}")
    private String clientId;
    private final RestClient restClient;
    private final String fields = "fields id, name, slug;\n";

    public GenreService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://api.igdb.com/v4/genres").build();
    }

    @Cacheable(value = "genres", key = "#id")
    public Set<GenreDTO> searchById(Long id){
        return this.restClient.post().body(fields + "where id = " + id + ";")
                .header("Client-ID", clientId)
                .header("Authorization", "Bearer " + oAuthService.getToken())
                .retrieve().body(new ParameterizedTypeReference<>() {});
    }
}
