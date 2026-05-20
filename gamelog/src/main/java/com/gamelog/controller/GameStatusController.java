package com.gamelog.controller;


import com.gamelog.dto.GameLogDTO;
import com.gamelog.dto.GameStatusDTO;
import com.gamelog.dto.GameStatusForm;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.GameStatusRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api/gameStatuses")
public class GameStatusController {
    @Autowired
    private GameStatusRepository gameStatusRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createGameStatus(@RequestBody GameStatusForm gameStatusForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();
        GameStatus gameLog;

        Optional<GameStatus> gameStatusOptional = gameStatusRepository.findByUserIdAndGameId(user.getId(), gameStatusForm.getGameId());
        if(gameStatusOptional.isPresent()){
            gameLog = gameStatusOptional.get();
            gameLog.setStatus(gameStatusForm.getStatus());
            gameStatusRepository.save(gameLog);
        }
        else {
            gameLog = gameStatusRepository.save(new GameStatus(user, gameStatusForm));
        }

        URI location = UriComponentsBuilder.fromUriString("/api/gameLogs/{gameLogId}").build(gameLog.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{gameLogId}")
    public GameStatusDTO getGameLog(@PathVariable Long gameLogId){
        Optional<GameStatus> gameLogOptional = gameStatusRepository.findById(gameLogId);
        if(gameLogOptional.isEmpty()){
            throw new GenericNotFoundException("Game Log not found for id: " + gameLogId);
        }

        GameStatus gameLog = gameLogOptional.get();
        return new GameStatusDTO(gameLog);
    }

    @DeleteMapping("/{gameLogId}")
    public ResponseEntity<?> deleteGameLog(@PathVariable @NonNull Long gameLogId){
        Optional<GameStatus> gameLogOptional = gameStatusRepository.findById(gameLogId);
        if(gameLogOptional.isEmpty()){
            throw new GenericNotFoundException("Game Log not found for id: " + gameLogId);
        }
        GameStatus gameLog = gameLogOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), gameLog.getUser().getUsername())){
           return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        gameStatusRepository.delete(gameLog);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
