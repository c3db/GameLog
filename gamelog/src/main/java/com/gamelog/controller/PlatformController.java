package com.gamelog.controller;

import com.gamelog.dto.PlatformDTO;
import com.gamelog.service.PlatformService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/platforms")
public class PlatformController {
    @Autowired
    private PlatformService platformService;

    @GetMapping("/{platformId}")
    public PlatformDTO getPlatformById(@PathVariable Long platformId){
        return platformService.searchById(platformId);
    }
}
