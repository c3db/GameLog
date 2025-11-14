package com.gamelog.exception;

public class InvalidRating extends RuntimeException{
    public InvalidRating(){
        super("Invalid rating.");
    }
}
