package com.gamelog.controller;

import com.gamelog.entity.Review;
import com.gamelog.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Collections;
import java.util.Map;

@ControllerAdvice
public class GlobalControllerExceptionHandler {
    @ExceptionHandler(IncorrectUsernameOrPassword.class)
    public ResponseEntity<Map<String, Object>> handleIncorrectAuth(IncorrectUsernameOrPassword ex){
        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(UsernameAlreadyExists.class)
    public ResponseEntity<Map<String, Object>> handleUsernameAlreadyExists(UsernameAlreadyExists ex){
        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<Map<String, Object>> handleUserNotFound(UserNotFound ex){
        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(InvalidRating.class)
    public ResponseEntity<Map<String, Object>> handleInvalidRating(InvalidRating ex){
        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(response);
    }

    @ExceptionHandler(ReviewsNotFound.class)
    public ResponseEntity<Map<String, Object>> handleReviewsNotFound(ReviewsNotFound ex){
        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
