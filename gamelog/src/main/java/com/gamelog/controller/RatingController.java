package com.gamelog.controller;

import com.gamelog.dto.RatingDTO;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.exception.UserNotFound;
import com.gamelog.dto.RatingForm;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class RatingController {
    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/setRating")
    public String createRating(@RequestBody RatingForm ratingForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new UserNotFound();
        }

        User user = userOptional.get();

        if(ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).isPresent()){
            Rating rating = ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).get();
            rating.setRating(ratingForm.getRating());
            ratingRepository.save(rating);
        }
        else{
            ratingRepository.save(new Rating(user, ratingForm.getGameId(), ratingForm.getRating()));
        }

        return "Rating created";
    }

    @GetMapping("/getRatingsForUser")
    public List<RatingDTO> getRatingForUser(@RequestParam String username){
        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new UserNotFound();
        }


        User user = userOptional.get();
        List<RatingDTO> list = ratingRepository.findByUserId(user.getId()).get().stream().map(RatingDTO::new).collect(Collectors.toList());

        return list;
    }

    @GetMapping("/getRatingForUserAndGame")
    public RatingDTO getRatingForUserAndGame(@RequestParam(name = "username") String username,@RequestParam Long gameId) {
        System.out.println(username);
        System.out.println(gameId);
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new UserNotFound();
        }

        User user = userOptional.get();
        Optional<Rating> ratingOptional = ratingRepository.findByUserIdAndGameId(user.getId(), gameId);

        return ratingOptional.map(RatingDTO::new).orElse(null);

    }
}
