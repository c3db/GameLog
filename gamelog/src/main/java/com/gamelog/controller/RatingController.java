package com.gamelog.controller;

import com.gamelog.dto.RatingDTO;
import com.gamelog.entity.Rating;
import com.gamelog.entity.User;
import com.gamelog.dto.RatingForm;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.RatingRepository;
import com.gamelog.repository.UserRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import javax.net.ssl.HttpsURLConnection;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class RatingController {
    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/ratings")
    public ResponseEntity<?> createRating(@RequestBody RatingForm ratingForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();
        Rating rating;

        if(ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).isPresent()){
            rating = ratingRepository.findByUserIdAndGameId(user.getId(), ratingForm.getGameId()).get();
            rating.setRating(ratingForm.getRating());
            ratingRepository.save(rating);
        }
        else{
            rating = ratingRepository.save(new Rating(user, ratingForm.getGameId(), ratingForm.getRating()));
        }

        URI location = UriComponentsBuilder.fromUriString("/api/ratings/{ratingId}").build(rating.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/ratings")
    public List<RatingDTO> getRatings(@RequestParam(name = "username") String username,@RequestParam(required = false) Long gameId){
        if(gameId == null){
            return getRatingsForUser(username);
        }
        else
            return Collections.singletonList(getRatingForUserAndGame(username, gameId));
    }

    @GetMapping("/ratings/{ratingId}")
    public RatingDTO getRating(@PathVariable @NonNull Long ratingId){
        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
        if(ratingOptional.isEmpty()){
            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
        }

        Rating rating = ratingOptional.get();
        return new RatingDTO(rating);
    }

    @PatchMapping("/ratings/{ratingId}")
    public ResponseEntity<?> updateRating(@PathVariable @NonNull Long ratingId, @RequestBody RatingForm ratingForm){
        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
        if(ratingOptional.isEmpty()){
            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
        }
        Rating rating = ratingOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), rating.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        rating.setRating(ratingForm.getRating());
        ratingRepository.save(rating);
        URI location = UriComponentsBuilder.fromPath("/api/ratings/{ratingId}").build(rating.getId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).header("Location", String.valueOf(location)).build();
    }

    @DeleteMapping("/ratings/{ratingId}")
    public ResponseEntity<?> deleteRating(@PathVariable @NonNull Long ratingId){
        Optional<Rating> ratingOptional = ratingRepository.findById(ratingId);
        if(ratingOptional.isEmpty()){
            throw new GenericNotFoundException("Rating not found for id: " + ratingId);
        }
        Rating rating = ratingOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), rating.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        ratingRepository.delete(rating);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    private List<RatingDTO> getRatingsForUser(String username){
        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();

        return ratingRepository.findByUserId(user.getId()).get().stream().map(RatingDTO::new).collect(Collectors.toList());
    }

    private RatingDTO getRatingForUserAndGame(String username, Long gameId) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new GenericNotFoundException("User not found.");
        }

        User user = userOptional.get();
        Optional<Rating> ratingOptional = ratingRepository.findByUserIdAndGameId(user.getId(), gameId);

        return ratingOptional.map(RatingDTO::new).orElse(null);
    }
}
