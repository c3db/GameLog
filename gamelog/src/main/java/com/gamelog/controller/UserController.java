package com.gamelog.controller;

import com.gamelog.dto.DiaryEntryDTO;
import com.gamelog.entity.User;
import com.gamelog.dto.UserInfoDTO;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.DiaryEntryRepository;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.ReviewRepository;
import com.gamelog.repository.UserRepository;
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
}
