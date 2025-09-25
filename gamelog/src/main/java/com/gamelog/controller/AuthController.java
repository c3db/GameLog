package com.gamelog.controller;

import com.gamelog.entity.Diary;
import com.gamelog.entity.Role;
import com.gamelog.entity.User;
import com.gamelog.exception.IncorrectUsernameOrPassword;
import com.gamelog.exception.UsernameAlreadyExists;
import com.gamelog.dto.LoginRegisterData;
import com.gamelog.repository.UserRepository;
import com.gamelog.security.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody LoginRegisterData registerData){
        if(userRepository.findByUsername(registerData.getUsername()).isPresent()){
            throw new UsernameAlreadyExists();
        }

        User user = initiateUser(registerData);

        user = userRepository.save(user);

        URI location = UriComponentsBuilder.fromUriString("/api/reviews/{reviewId}").build(user.getId());

        return ResponseEntity.created(location).build();
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody User loginUser){
        Optional<User> repUser = userRepository.findByUsername(loginUser.getUsername());
        if(repUser.isEmpty()){
            throw new IncorrectUsernameOrPassword();
        }
        User user = repUser.get();
        if(!passwordEncoder.matches(loginUser.getPassword(), user.getPassword())){
            throw new IncorrectUsernameOrPassword();
        }
        String token = jwtUtil.generateToken(loginUser.getUsername());
        return ResponseEntity.ok(Collections.singletonMap("jwt-token", token));
    }

    private User initiateUser(LoginRegisterData registerData){
        User user = new User();
        user.setUsername(registerData.getUsername());
        String encodedPassword = passwordEncoder.encode(registerData.getPassword());
        user.setPassword(encodedPassword);

        if(userRepository.count() == 0){
            user.addRoleToUser(new Role("ADMIN"));
        }
        else {
            user.addRoleToUser(new Role("USER"));
        }

        user.setDiary(new Diary());

        return user;
    }
}
