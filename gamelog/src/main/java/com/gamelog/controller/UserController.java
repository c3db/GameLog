package com.gamelog.controller;

import com.gamelog.entity.DiaryEntry;
import com.gamelog.entity.User;
import com.gamelog.dto.UserInfoDTO;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public UserInfoDTO getUserDetails(@RequestParam String username){
        if(userRepository.findByUsername(username).isPresent()){
            User user = userRepository.findByUsername(username).get();

            return new UserInfoDTO(user);
        }

        throw new GenericNotFoundException("User not found.");
    }

    @GetMapping("/users/{userId}")
    public UserInfoDTO getUser(@PathVariable Long userId){
        Optional<User> userOptional = userRepository.findById(userId);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        return new UserInfoDTO(userOptional.get());
    }
}
