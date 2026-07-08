package com.gamelog.controller;

import com.gamelog.dto.*;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.UserRepository;
import com.gamelog.service.GameService;
import com.gamelog.service.SteamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/steam")
public class SteamController {
    @Autowired
    private SteamService steamService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GameService gameService;


    @GetMapping("/recentlyPlayed")
    public List<GameDTO> getRecentlyPlayed(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }
        User user = userOptional.get();

        SteamResponse<SteamRecentlyPlayed> recentlyPlayedSteamResponse = steamService.getRecentGames(user.getSteamId());

        return gameService.getGamesFromSteam(recentlyPlayedSteamResponse);
    }

    @GetMapping("/user/{steamid}")
    public SteamResponse<Players> getSteamUser(@PathVariable String steamid){
        return steamService.getSteamUser(steamid);
    }

    @PostMapping()
    public ResponseEntity<?> saveSteamId(@RequestBody SteamUserForm steamUser){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        SteamResponse<Players> player = steamService.getSteamUser(steamUser.getSteamid());
        if(player.getResponse().getPlayers().isEmpty()){
            throw new RuntimeException("Invalid steamid");
        }

        User user = userOptional.get();

        user.setSteamId(steamUser.getSteamid());

        userRepository.save(user);

        return ResponseEntity.ok().build();
    }
}
