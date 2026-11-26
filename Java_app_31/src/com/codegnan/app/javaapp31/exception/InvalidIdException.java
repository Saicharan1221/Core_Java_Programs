package com.codegnan.app.javaapp31.exception;
//public class InvalidIdException extends Exception
public class InvalidIdException extends RuntimeException {

    public InvalidIdException(String message){
        super(message);
    }
}
