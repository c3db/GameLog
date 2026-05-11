package com.gamelog.controller;

import com.gamelog.dto.ReviewDTO;
import com.gamelog.dto.ReviewForm;
import com.gamelog.entity.Review;
import com.gamelog.entity.User;
import com.gamelog.exception.GenericNotFoundException;
import com.gamelog.repository.ReviewRepository;
import com.gamelog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping()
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

    @GetMapping("/{reviewId}")
    public ReviewDTO getReview(@PathVariable Long reviewId){
        Optional<Review> reviewOptional = reviewRepository.findById(reviewId);
        if(reviewOptional.isEmpty()){
            throw new GenericNotFoundException("Review not found.");
        }

        return new ReviewDTO(reviewOptional.get());
    }

    @GetMapping("/game/{gameId}")
    public Page<ReviewDTO> getUserReviews(@PathVariable @NonNull Long gameId, Pageable pageable){
        String username = SecurityContextHolder.getContext().getAuthentication().getPrincipal().toString();

        Optional<User> userOptional = userRepository.findByUsername(username);
        if(userOptional.isEmpty()){
            throw new GenericNotFoundException("User not found.");
        }
        User user = userOptional.get();

        return reviewRepository.findByUserIdAndGameId(user.getId(), gameId, pageable);
    }

    @PatchMapping("/{reviewId}")
    public ResponseEntity<?> updateReview(@PathVariable @NonNull Long reviewId, @RequestBody ReviewForm reviewForm){
        Optional<Review> reviewOptional = reviewRepository.findById(reviewId);
        if(reviewOptional.isEmpty()){
            throw new GenericNotFoundException("Review not found for id: " + reviewId);
        }
        Review oldReview = reviewOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), oldReview.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        oldReview.setReview(reviewForm.getReview());
        reviewRepository.save(oldReview);
        URI location = UriComponentsBuilder.fromPath("/api/reviews/{reviewId}").build(oldReview.getId());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).header("Location", String.valueOf(location)).build();
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> deleteReview(@PathVariable @NonNull Long reviewId){
        Optional<Review> reviewOptional = reviewRepository.findById(reviewId);
        if(reviewOptional.isEmpty()){
            throw new GenericNotFoundException("Review not found for id: " + reviewId);
        }
        Review review = reviewOptional.get();
        if(!Objects.equals(SecurityContextHolder.getContext().getAuthentication().getName(), review.getUser().getUsername())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        reviewRepository.delete(review);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
