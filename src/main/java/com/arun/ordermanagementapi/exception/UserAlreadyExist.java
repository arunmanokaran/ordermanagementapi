package com.arun.ordermanagementapi.exception;

public class UserAlreadyExist extends RuntimeException {
    
    public UserAlreadyExist(String message) {
        super(message);
    }
    
}
