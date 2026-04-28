package com.gamelog.controller;

import com.gamelog.dto.GameLogDTO;
import com.gamelog.dto.GameLogForm;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.GameStatusRepository;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.UserRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/gameLogs")
public class GameLogController {
    @Autowired
    private RatingRepository ratingRepository;
    @Autowired
    private GameStatusRepository gameStatusRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{gameId}")
    public ResponseEntity<GameLogDTO> getGameLog(@PathVariable @NonNull Long gameId){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }
        User user = userOptional.get();
        Optional<GameStatus> gameStatusOptional = gameStatusRepository.findByUserIdAndGameId(user.getId(), gameId);
        Optional<Rating> ratingOptional = ratingRepository.findByUserIdAndGameId(user.getId(), gameId);

        if(gameStatusOptional.isEmpty() || ratingOptional.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        GameLogDTO gameLog = new GameLogDTO(gameStatusOptional.get().getStatus(), ratingOptional.get().getRating());
        return ResponseEntity.ok(gameLog);
    }

    @PostMapping
    public ResponseEntity<?> createGameLog(@RequestBody GameLogForm gameLogForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();

        GameStatus gameLog = saveGameStatus(user, gameLogForm);
        Rating rating = saveGameRating(user, gameLogForm);


        URI location = UriComponentsBuilder.fromUriString("/api/games/{gameId}/gameLogs").build(gameLogForm.getGameId());

        return ResponseEntity.created(location).build();
    }

    private GameStatus saveGameStatus(User user, GameLogForm gameLogForm){
        GameStatus gameLog;

        Optional<GameStatus> gameStatusOptional = gameStatusRepository.findByUserIdAndGameId(user.getId(), gameLogForm.getGameId());
        if(gameStatusOptional.isPresent()){
            gameLog = gameStatusOptional.get();
            gameLog.setStatus(gameLogForm.getGameStatus());
            gameStatusRepository.save(gameLog);
        }
        else {
            gameLog = gameStatusRepository.save(new GameStatus(user, gameLogForm.getGameId(), gameLogForm.getGameStatus()));
        }

        return gameLog;
    }

    private Rating saveGameRating(User user, GameLogForm gameLogForm){
        Rating rating;

        if(ratingRepository.findByUserIdAndGameId(user.getId(), gameLogForm.getGameId()).isPresent()){
            rating = ratingRepository.findByUserIdAndGameId(user.getId(), gameLogForm.getGameId()).get();
            rating.setRating(gameLogForm.getRating());
            ratingRepository.save(rating);
        }
        else{
            rating = ratingRepository.save(new Rating(user, gameLogForm.getGameId(), gameLogForm.getRating()));
        }

        return rating;
    }
}
