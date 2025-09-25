package com.gamelog.controller;

import com.gamelog.dto.ReviewDTO;
import com.gamelog.dto.ReviewForm;
import com.gamelog.entity.Review;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.ReviewRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.*;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api")
public class ReviewController {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/reviews")
    public ResponseEntity<?> createReview(@RequestBody ReviewForm reviewForm){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }
        User user = userOptional.get();

        Review review = new Review(reviewForm, user);
        review = reviewRepository.save(review);

        URI location = UriComponentsBuilder.fromUriString("/api/reviews/{reviewId}").build(review.getId());

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/reviews")
    public List<ReviewDTO> getReviews(@RequestParam(required = false) Long userId, @RequestParam Long gameId){
        Optional<List<Review>> reviews;

        if(userId != null){
            reviews = reviewRepository.findByUserIdAndGameId(userId, gameId);
        }else {
            reviews = reviewRepository.findByGameId(gameId);
        }

        if(reviews.isEmpty()){
            throw new GenericNotFoundException("Review not found.");
        }

        return reviews.get().stream().map(ReviewDTO::new).collect(Collectors.toList());
    }

    @GetMapping("/reviews/{reviewId}")
    public ReviewDTO getReview(@PathVariable Long reviewId){
        Optional<Review> reviewOptional = reviewRepository.findById(reviewId);
        if(reviewOptional.isEmpty()){
            throw new GenericNotFoundException("Review not found.");
        }

        return new ReviewDTO(reviewOptional.get());
    }

    @PutMapping("reviews")
    public ResponseEntity<?> updateReview(@RequestBody Review review){
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), review.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        Optional<User> user = userRepository.findByUsername(review.getUser().getUsername());
        review.setUser(user.get());
        UriComponentsBuilder locationComponentsBuilder = UriComponentsBuilder.fromUriString("/api/reviews/{reviewId}");

        if(review.getId() == null){
            Review newReview = reviewRepository.save(review);
            URI location = locationComponentsBuilder.build(newReview.getId());
            return ResponseEntity.created(location).build();
        }

        Optional<Review> reviewOptional = reviewRepository.findById(review.getId());
        if(reviewOptional.isPresent()){
            reviewRepository.save(review);
            URI location = locationComponentsBuilder.build(review.getId());
            return ResponseEntity.status(HttpStatus.OK).header("Location", String.valueOf(location)).build();
        }

        review.setId(null);
        review = reviewRepository.save(review);
        URI location = locationComponentsBuilder.build(review.getId());
        return ResponseEntity.status(HttpStatus.CREATED).header("Location", String.valueOf(location)).build();
    }
}
