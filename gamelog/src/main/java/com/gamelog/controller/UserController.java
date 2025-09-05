package com.gamelog.controller;

import com.gamelog.entity.User;
import com.gamelog.exception.UserNotFound;
import com.gamelog.dto.UserInfoDTO;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/getUserInfo")
    public UserInfoDTO getUserDetails(@RequestParam String username){
        if(userRepository.findByUsername(username).isPresent()){
            User user = userRepository.findByUsername(username).get();

            return new UserInfoDTO(user);
        }

        throw new UserNotFound();
    }
}
