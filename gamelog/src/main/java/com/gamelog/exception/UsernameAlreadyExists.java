package com.gamelog.exception;

public class UsernameAlreadyExists extends RuntimeException{
    public UsernameAlreadyExists(){
        super("Username already exists.");
    }

    public UsernameAlreadyExists(String msg){
        super(msg);
    }
}
