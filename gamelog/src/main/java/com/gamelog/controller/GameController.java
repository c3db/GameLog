package com.gamelog.controller;

import com.gamelog.dto.GameDTO;
import com.gamelog.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class GameController {
    @Autowired
    private GameService gameService;

    @GetMapping("/games")
    public Set<GameDTO> getGames(@RequestParam String name, @RequestParam int limit){
        return gameService.searchByName(name, limit);
    }

    @GetMapping("/games/{gameId}")
    public Set<GameDTO> getGameById(@PathVariable Long gameId){
        return gameService.searchById(gameId);
    }
}
