package com.gamelog.controller;

import com.gamelog.dto.GenreDTO;
import com.gamelog.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    @Autowired
    private GenreService genreService;

    @GetMapping("/{genreId}")
    public Set<GenreDTO> getGenreById(@PathVariable Long genreId){
        return genreService.searchById(genreId);
    }
}
