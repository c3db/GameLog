package com.gamelog.controller;

import com.gamelog.dto.GameLogDTO;
import com.gamelog.dto.GameLogForm;
import com.gamelog.dto.GameStatusDTO;
import com.gamelog.dto.GameStatusForm;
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
import java.util.Date;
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
    public ResponseEntity<GameStatusDTO> getGameLog(@PathVariable @NonNull Long gameId){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }
        User user = userOptional.get();
        Optional<GameStatus> gameStatusOptional = gameStatusRepository.findByUserIdAndGameId(user.getId(), gameId);

        if(gameStatusOptional.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        GameStatus status = gameStatusOptional.get();
        return ResponseEntity.ok(new GameStatusDTO(status));
    }

    @PostMapping
    public ResponseEntity<?> createGameLog(@RequestBody GameStatusForm gameStatusForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();

        GameStatus gameStatus = saveGameStatus(user, gameStatusForm);


        URI location = UriComponentsBuilder.fromUriString("/api/games/{gameId}/gameLogs").build(gameStatusForm.getGameId());

        return ResponseEntity.created(location).build();
    }

    private GameStatus saveGameStatus(User user, GameStatusForm gameStatusForm){
        GameStatus gameStatus;

        Optional<GameStatus> gameStatusOptional = gameStatusRepository.findByUserIdAndGameId(user.getId(), gameStatusForm.getGameId());
        if(gameStatusOptional.isPresent()){
            gameStatus = gameStatusOptional.get();
            gameStatus.setStatus(gameStatusForm.getStatus());
            gameStatus.setRating(gameStatusForm.getRating());
            gameStatusRepository.save(gameStatus);
        }
        else {
            gameStatus = gameStatusRepository.save(new GameStatus(user, gameStatusForm));
        }

        return gameStatus;
    }
}
