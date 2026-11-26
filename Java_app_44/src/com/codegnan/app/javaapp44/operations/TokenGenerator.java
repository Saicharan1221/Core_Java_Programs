package com.codegnan.app.javaapp44.operations;

public class TokenGenerator {
    private  int tokenNumber;
    //public synchronized int getTokenNumber(){
    public  int getTokenNumber(){
        synchronized (this) {
            tokenNumber++;
        }

        return tokenNumber;

    }

}
