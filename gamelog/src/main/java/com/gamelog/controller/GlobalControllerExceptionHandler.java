package com.gamelog.controller;

import com.gamelog.exception.*;
import jakarta.validation.ConstraintViolationException;
import org.hibernate.PropertyValueException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.net.ConnectException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalControllerExceptionHandler {
//    @ExceptionHandler(IncorrectUsernameOrPassword.class)
//    public ResponseEntity<Map<String, Object>> handleIncorrectAuth(IncorrectUsernameOrPassword ex){
//        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
//        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
//    }
//
//    @ExceptionHandler(UsernameAlreadyExists.class)
//    public ResponseEntity<Map<String, Object>> handleUsernameAlreadyExists(UsernameAlreadyExists ex){
//        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
//        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
//    }
//
//    @ExceptionHandler(InvalidRating.class)
//    public ResponseEntity<Map<String, Object>> handleInvalidRating(InvalidRating ex){
//        Map<String, Object> response = Collections.singletonMap("error", ex.getMessage());
//        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(response);
//    }
//
    @ExceptionHandler(GenericNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleGenericNotFound(GenericNotFoundException ex){
        Map<String, Object> response = Collections.singletonMap("title", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
//
//    @ExceptionHandler({ TypeNotPresentException.class,
//                        MethodArgumentTypeMismatchException.class})
//    public ResponseEntity<Map<String, String>> handleMismatchException(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.BAD_REQUEST.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(MissingServletRequestParameterException.class)
//    public ResponseEntity<Map<String, String>> handleMissingParamException(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.BAD_REQUEST.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(ConnectException.class)
//    public ResponseEntity<Map<String, String>> handleConnectionException(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.SERVICE_UNAVAILABLE.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.SERVICE_UNAVAILABLE);
//    }
//
//    @ExceptionHandler(NoHandlerFoundException.class)
//    public ResponseEntity<Map<String, String>> handleNoHandler(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.NOT_FOUND.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler(NoSuchElementException.class)
//    public ResponseEntity<Map<String, String>> handleNoSuchElement(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.NOT_FOUND.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler(PropertyValueException.class)
//    public ResponseEntity<Map<String, String>> handlePropertyValueException(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.BAD_REQUEST.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(ConstraintViolationException.class)
//    public ResponseEntity<Map<String, String>> handleValidationFailed(Exception exception){
//        Map<String, String> errorResponse = new HashMap<>();
//
//        errorResponse.put("message", exception.getMessage());
//        errorResponse.put("status", HttpStatus.BAD_REQUEST.toString());
//        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
//    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception){
        Map<String, String> errorResponse = new HashMap<>();

        errorResponse.put("title", exception.getMessage());
        errorResponse.put("status", HttpStatus.BAD_REQUEST.toString());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
}
