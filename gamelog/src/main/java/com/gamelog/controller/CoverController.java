package com.gamelog.controller;

import com.gamelog.dto.CoverDTO;
import com.gamelog.service.CoverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api")
public class CoverController {
    @Autowired
    private CoverService coverService;

    @GetMapping("/covers/{coverId}")
    public Set<CoverDTO> getCoverbyId(@PathVariable Long coverId){
        return coverService.searchById(coverId);
    }

    @GetMapping("/covers")
    public Set<CoverDTO> getCoverByGame(@RequestParam Long gameId){
        return coverService.searchByGame(gameId);
    }
}
