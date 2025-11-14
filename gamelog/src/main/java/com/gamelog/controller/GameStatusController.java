package com.gamelog.controller;

import com.gamelog.dto.GameStatusDTO;
import com.gamelog.dto.GameStatusForm;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.GameLogRepository;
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
@RequestMapping("/api/gameLogs")
public class GameStatusController {
    @Autowired
    private GameLogRepository gameLogRepository;
    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> createGameLog(@RequestBody GameStatusForm gameLogForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();
        GameStatus gameLog;

        Optional<GameStatus> gameStatusOptional = gameLogRepository.findByUserIdAndGameId(user.getId(), gameLogForm.getGameId());
        if(gameStatusOptional.isPresent()){
            gameLog = gameStatusOptional.get();
            gameLog.setStatus(gameLogForm.getStatus());
            gameLogRepository.save(gameLog);
        }
        else {
            gameLog = gameLogRepository.save(new GameStatus(user, gameLogForm.getGameId(), gameLogForm.getStatus()));
        }

        URI location = UriComponentsBuilder.fromUriString("/api/gameLogs/{gameLogId}").build(gameLog.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{gameLogId}")
    public GameStatusDTO getGameLog(@PathVariable Long gameLogId){
        Optional<GameStatus> gameLogOptional = gameLogRepository.findById(gameLogId);
        if(gameLogOptional.isEmpty()){
            throw new GenericNotFoundException("Game Log not found for id: " + gameLogId);
        }

        GameStatus gameLog = gameLogOptional.get();
        return new GameStatusDTO(gameLog);
    }

    @DeleteMapping("/{gameLogId}")
    public ResponseEntity<?> deleteGameLog(@PathVariable @NonNull Long gameLogId){
        Optional<GameStatus> gameLogOptional = gameLogRepository.findById(gameLogId);
        if(gameLogOptional.isEmpty()){
            throw new GenericNotFoundException("Game Log not found for id: " + gameLogId);
        }
        GameStatus gameLog = gameLogOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), gameLog.getUser().getUsername())){
           return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        gameLogRepository.delete(gameLog);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
