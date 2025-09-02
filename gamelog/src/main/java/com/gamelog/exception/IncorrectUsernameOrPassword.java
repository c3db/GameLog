package com.gamelog.exception;

public class IncorrectUsernameOrPassword extends RuntimeException{
    public IncorrectUsernameOrPassword(){
        super("Incorrect username or password.");
    }

    public IncorrectUsernameOrPassword(String msg){
        super(msg);
    }
}
