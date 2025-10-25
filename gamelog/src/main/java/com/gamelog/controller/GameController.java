package com.gamelog.controller;

import com.gamelog.dto.GameDTO;
import com.gamelog.dto.RatingAverageAndCount;
import com.gamelog.dto.ReviewDTO;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.ReviewRepository;
import com.gamelog.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    public Set<GameDTO> getGames(@RequestParam String name, @RequestParam int limit){
        return gameService.searchByName(name, limit);
    }

    @GetMapping("/{gameId}")
    public Set<GameDTO> getGameById(@PathVariable Long gameId){
        return gameService.searchById(gameId);
    }

    @GetMapping("/{gameId}/reviews")
    public Page<ReviewDTO> getGameReviews(@PathVariable Long gameId, Pageable pageable) {
        return reviewRepository.findByGameId(gameId, pageable);
    }

    @GetMapping("/{gameId}/ratings")
    public RatingAverageAndCount getGameRating(@PathVariable Long gameId){
        Double ratingAverage = ratingRepository.calculateAverageRating(gameId);
        Long ratingCount = ratingRepository.countByGameId(gameId);

        return new RatingAverageAndCount(ratingAverage, ratingCount);
    }

}
