package com.codegnan.app.javaapp44.thread;

import com.codegnan.app.javaapp44.operations.TokenGenerator;

import static java.lang.System.out;

public class CounterAThread extends Thread {
    private TokenGenerator tokenGenerator;
    public CounterAThread(TokenGenerator tokenGenerator){
        this.tokenGenerator=tokenGenerator;
    }

    @Override
    public void run(){
        for(int i=1;i<=10;i++) {
            int tokenNumber = tokenGenerator.getTokenNumber();
            out.println("Counter A :" + tokenNumber);


            try {
                Thread.sleep(1000);

            } catch (InterruptedException interruptedException) {
                throw new RuntimeException(interruptedException);
            }

        }
    }
}
