package com.codegnan.app.javaapp44.thread;

import com.codegnan.app.javaapp44.operations.TokenGenerator;

import static java.lang.System.out;

public class CounterBThread extends Thread {
    private TokenGenerator tokenGenerator;
    public CounterBThread(TokenGenerator tokenGenerator){
        this.tokenGenerator=tokenGenerator;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            int tokenNumber = tokenGenerator.getTokenNumber();
            out.println("Counter B :" + tokenNumber);


            try {
                Thread.sleep(1000);

            } catch (InterruptedException interruptedException) {
                throw new RuntimeException(interruptedException);
            }

        }
    }
}
