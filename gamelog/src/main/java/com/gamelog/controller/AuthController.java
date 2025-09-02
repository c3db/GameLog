package com.gamelog.controller;

import com.gamelog.entity.User;
import com.gamelog.exception.IncorrectUsernameOrPassword;
import com.gamelog.exception.UsernameAlreadyExists;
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
    public ResponseEntity<String> register(@RequestBody User user){
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new UsernameAlreadyExists();
        }

        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user = userRepository.save(user);

        return ResponseEntity.ok("Account created.");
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
}
