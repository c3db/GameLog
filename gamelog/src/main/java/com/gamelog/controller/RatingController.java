package com.gamelog.controller;

import com.gamelog.dto.RatingDTO;
import com.gamelog.dto.TopGamesSinceDTO;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.dto.RatingForm;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {
    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private UserRepository userRepository;

//    @PostMapping
//    public ResponseEntity<?> createRating(@RequestBody RatingForm ratingForm){
//        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();
//
//        Optional<User> userOptional = userRepository.findByUsername(username);
//        if(userOptional.isEmpty()){
//            throw new GenericNotFoundException("User not found.");
//        }
//
//        User user = userOptional.get();
//        Rating rating;
//
//        if(ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).isPresent()){
//            rating = ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).get();
//            rating.setRating(ratingForm.getRating());
//            ratingRepository.save(rating);
//        }
//        else{
//            rating = ratingRepository.save(new Rating(user, ratingForm.getGameId(), ratingForm.getRating(), new Date()));
//        }
//
//        URI location = UriComponentsBuilder.fromUriString("/api/ratings/{ratingId}").build(rating.getId());
//
//        return ResponseEntity.created(location).build();
//    }

    @GetMapping("/{ratingId}")
    public RatingDTO getRating(@PathVariable @NonNull Long ratingId){
        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
        if(ratingOptional.isEmpty()){
            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
        }

        Rating rating = ratingOptional.get();
        return new RatingDTO(rating);
    }

    @GetMapping("/popularGames")
    public Page<Long> getPopularGames(@PathVariable @Nullable LocalDate since, Pageable pageable){
        Timestamp timestamp;
        if(since == null){
             timestamp = Timestamp.valueOf(LocalDate.now().minusWeeks(1).atStartOfDay());
        }else{
            timestamp = Timestamp.valueOf(since.atStartOfDay());
        }

        return ratingRepository.findTopGamesSince(timestamp, pageable);
    }

//    @PatchMapping("/{ratingId}")
//    public ResponseEntity<?> updateRating(@PathVariable @NonNull Long ratingId, @RequestBody RatingForm ratingForm){
//        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
//        if(ratingOptional.isEmpty()){
//            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
//        }
//        Rating rating = ratingOptional.get();
//        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), rating.getUser().getUsername())){
//            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
//        }
//
//        rating.setRating(ratingForm.getRating());
//        ratingRepository.save(rating);
//        URI location = UriComponentsBuilder.fromPath("/api/ratings/{ratingId}").build(rating.getId());
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).header("Location", String.valueOf(location)).build();
//    }
//
//    @DeleteMapping("/{ratingId}")
//    public ResponseEntity<?> deleteRating(@PathVariable @NonNull Long ratingId){
//        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
//        if(ratingOptional.isEmpty()){
//            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
//        }
//        Rating rating = ratingOptional.get();
//        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), rating.getUser().getUsername())){
//            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
//        }
//        ratingRepository.delete(rating);
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }
}
