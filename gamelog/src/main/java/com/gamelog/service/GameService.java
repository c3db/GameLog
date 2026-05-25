package com.gamelog.service;

import com.gamelog.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class GameService {
  @Autowired
  private OAuthService oAuthService;
  @Autowired
  private CacheManager cacheManager;
  @Autowired
  private CoverService coverService;
  @Value("${client_id}")
  private String clientId;
  private final RestClient restClient;
  private final RestClient popularityRestClient;
  private final RestClient restClientIGDB;
  private final String fields = "fields id, name, slug, summary, cover, first_release_date, artworks," +
          " genres, platforms, involved_companies, dlcs, similar_games;\n";
  private final String ignore = "game_type != 1 & game_type != 2 & game_type != 3 & game_type != 5 & game_type != 7 & game_type != 13 & game_type != 14;";

  public GameService(RestClient.Builder builder) {
    this.restClient = builder.baseUrl("https://api.igdb.com/v4/games").build();
    this.restClientIGDB = builder.baseUrl("https://api.igdb.com/v4/external_games").build();
    this.popularityRestClient = builder.baseUrl("https://api.igdb.com/v4/popularity_primitives").build();
  }

  private void storeSlug(GameDTO game){
    Cache cache = cacheManager.getCache("slugs");
    if(cache != null && game != null){
      cache.put(game.getSlug(), game.getId());
    }
  }

  private void storeGame(GameDTO game){
    Cache cache = cacheManager.getCache("games");
    if(cache != null && game != null){
      cache.put(game.getId(), game);
    }
  }

  public List<GameDTO> searchByName(String name, int limit, int offset) {
    List<GameDTO> games = this.restClient.post().body(fields + "search \"" + name + "\";\n limit " + limit + ";\n offset " + offset + "; \n where " + ignore)
            .header("Client-ID", clientId)
            .header("Authorization", "Bearer " + oAuthService.getToken())
            .retrieve().body(new ParameterizedTypeReference<>() {
            });

    Cache cache = cacheManager.getCache("games");
    if(cache != null && games != null) {
      for (GameDTO game : games) {
        cache.put(game.getId(), game);
        storeSlug(game);
      }
    }
    return games;
  }

  public List<PopularGamesDTO> getPopularGames(int limit, int offset){
      return this.popularityRestClient.post().body("fields game_id, value, popularity_type; sort value desc; limit " + limit+ "; where popularity_type = 3;")
              .header("Client-ID", clientId)
              .header("Authorization", "Bearer " + oAuthService.getToken())
              .retrieve().body(new ParameterizedTypeReference<>() {
              });
  }

  public GameDTO searchBySlug(String slug){
    Cache cache = cacheManager.getCache("slugs");
      if(cache != null){
        Cache.ValueWrapper id = cache.get(slug);
        if(id != null){
          Cache gameCache = cacheManager.getCache("games");
          if(gameCache != null){
            Cache.ValueWrapper game = gameCache.get(id.get());
            if(game != null)
              return (GameDTO) game.get();
          }
        }
      }

      GameDTO game = Objects.requireNonNull(this.restClient.post().body(fields + "where slug = " + "\"" + slug + "\"" + ";")
                      .header("Client-ID", clientId)
                      .header("Authorization", "Bearer " + oAuthService.getToken())
                      .retrieve().body(new ParameterizedTypeReference<Set<GameDTO>>() {}))
              .stream().findFirst()
              .orElse(null);

      storeGame(game);
      storeSlug(game);

    return game;
  }

  @Cacheable(value = "games", key = "#id")
  public GameDTO searchById(Long id) {
    GameDTO game = Objects.requireNonNull(this.restClient.post().body(fields + "where id = " + id + ";")
                    .header("Client-ID", clientId)
                    .header("Authorization", "Bearer " + oAuthService.getToken())
                    .retrieve().body(new ParameterizedTypeReference<Set<GameDTO>>() {
                    }))
            .stream()
            .findFirst()
            .orElse(null);
    storeSlug(game);

    return game;
  }


  public List<GameDTO> searchByIds(List<Long> gameIds) {
    String ids = gameIds.stream()
            .filter(Objects::nonNull)
            .distinct()
            .map(String::valueOf)
            .collect(Collectors.joining(","));


    String body = fields + "where id = (%s);".formatted(ids);

    return this.restClient.post().body(body)
                    .header("Client-ID", clientId)
                    .header("Authorization", "Bearer " + oAuthService.getToken())
                    .retrieve().body(new ParameterizedTypeReference<List<GameDTO>>() {
                    });
  }

  public List<ExternalGame> getExternalGames(List<String> gameIds){
    String ids = gameIds.stream()
            .map(id -> "\"" + id + "\"")
            .collect(Collectors.joining(","));

    String body = " fields game,uid;\nwhere uid = (%s) & external_game_source = 1;".formatted(ids);

    return this.restClientIGDB.post().body(body)
            .header("Client-ID", clientId)
            .header("Authorization", "Bearer " + oAuthService.getToken())
            .retrieve().body(new ParameterizedTypeReference<List<ExternalGame>>() {});
  }

  public List<GameDTO> getGamesFromSteam(SteamResponse<SteamRecentlyPlayed> steamResponse){
    SteamRecentlyPlayed recentlyPlayed = steamResponse.getResponse();

    List<String> ids = steamResponse.getResponse()
            .getGames()
            .stream()
            .map(SteamGame::getAppid)
            .toList();

    List<ExternalGame> externalGames = getExternalGames(ids);

    List<Long> externalGamesIds = externalGames.stream().map(ExternalGame::getGame).toList();

    return searchByIds(externalGamesIds);
  }
}
