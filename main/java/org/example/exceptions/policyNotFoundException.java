package org.example.exceptions;

public class policyNotFoundException extends RuntimeException{
    public policyNotFoundException(String message){
        super(message);
    }
}
