package com.gamelog.controller;

import com.gamelog.dto.*;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.GameStatusRepository;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.ReviewRepository;
import com.gamelog.repository.UserRepository;
import com.gamelog.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/games")
public class GameController {
    @Autowired
    private GameService gameService;
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private RatingRepository ratingRepository;
    @Autowired
    private GameStatusRepository gameStatusRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<GameDTO> getGames(@RequestParam String name, @RequestParam int limit, @RequestParam int offset){
        return gameService.searchByName(name, limit, offset);
    }

    @GetMapping("/{gameId}")
    public GameDTO getGameById(@PathVariable @NonNull Long gameId){
        return gameService.searchById(gameId);
    }

    @GetMapping("/slug/{slug}")
    public GameDTO getGameBySlug(@PathVariable @NonNull String slug){
        return gameService.searchBySlug(slug);
    }

    @GetMapping("/{gameId}/reviews")
    public Page<ReviewDTO> getGameReviews(@PathVariable @NonNull Long gameId, Pageable pageable) {
        return reviewRepository.findByGameId(gameId, pageable);
    }

    @GetMapping("/{gameId}/ratings")
    public RatingAverageAndCount getGameRating(@PathVariable @NonNull Long gameId){
        Double ratingAverage = ratingRepository.calculateAverageRating(gameId, GameStatusTypes.BACKLOG);
        Long ratingCount = ratingRepository.countByGameIdAndGameStatus_GameStatusNotAndRatingNot(gameId, GameStatusTypes.BACKLOG, 0.0);

        return new RatingAverageAndCount(ratingAverage, ratingCount);
    }

    @GetMapping("/popularIGDB")
    public List<PopularGamesDTO> getPopularGames(@RequestParam int limit, @RequestParam int offset){
        return gameService.getPopularGames(limit, offset);
    }

    @GetMapping("/popular")
    public Page<GameStatusDTO> getPopularGames(Pageable pageable){
        Page<GameStatus> gameStatusPage = gameStatusRepository.findAll(pageable);

        return gameStatusPage.map(GameStatusDTO::new);
    }
}
