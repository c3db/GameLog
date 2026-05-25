package com.gamelog.controller;

import com.gamelog.dto.DiaryEntryDTO;
import com.gamelog.dto.GameLogDTO;
import com.gamelog.dto.GameStatusDTO;
import com.gamelog.entity.GameStatus;
import com.gamelog.entity.GameStatusTypes;
import com.gamelog.entity.User;
import com.gamelog.dto.UserInfoDTO;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RatingRepository ratingRepository;
    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private DiaryEntryRepository diaryEntryRepository;
    @Autowired
    private GameStatusRepository gameStatusRepository;

    @GetMapping
    public UserInfoDTO getUserDetails(@RequestParam String username){
        if(userRepository.findByUsername(username).isPresent()){
            User user = userRepository.findByUsername(username).get();

            return new UserInfoDTO(user);
        }

        throw new GenericNotFoundException("User not found.");
    }

    @GetMapping("/{userId}")
    public UserInfoDTO getUser(@PathVariable Long userId){
        Optional<User> userOptional = userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        return new UserInfoDTO(userOptional.get());
    }

    @GetMapping("/{userId}/diaryEntries")
    public Page<DiaryEntryDTO> getDiaryEntries(@PathVariable Long userId, Pageable pageable){
        return diaryEntryRepository.findByUserId(userId, pageable);
    }

    @GetMapping("/{userId}/recentlyPlayed")
    public Page<GameStatusDTO> getRecentlyPlayed(@PathVariable Long userId, Pageable pageable){
        return gameStatusRepository.findByUserIdAndGameStatusNot(userId, GameStatusTypes.BACKLOG, pageable);
    }

    @GetMapping("/{userId}/gameLogCount")
    public Integer getGameLogCount(@PathVariable Long userId){
        return gameStatusRepository.countByUserIdAndGameStatusNot(userId, GameStatusTypes.BACKLOG);
    }

    @GetMapping("/{userId}/backlog")
    public Page<GameStatusDTO> getBacklog(@PathVariable Long userId, Pageable pageable){
        return gameStatusRepository.findByUserIdAndGameStatus(userId, GameStatusTypes.BACKLOG, pageable);
    }
}
