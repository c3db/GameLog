package com.gamelog.exception;

public class ReviewsNotFound extends RuntimeException{
    public ReviewsNotFound(){
        super("Reviews not found.");
    }
}
