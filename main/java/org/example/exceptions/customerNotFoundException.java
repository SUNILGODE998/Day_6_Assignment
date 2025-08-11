package org.example.exceptions;

public class customerNotFoundException extends RuntimeException{
    public customerNotFoundException(String message){
        super(message);
    }

}
