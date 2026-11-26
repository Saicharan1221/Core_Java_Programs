package com.codegnan.app.javaapp42.thread;

import com.codegnan.app.javaapp42.mathematics.Division;
import com.codegnan.app.javaapp42.mathematics.Multiplication;

import static java.lang.System.out;

public class MultiplicationThread extends  Thread {
    @Override
    public void run(){

            for(int i=1;i<=5;i++) {
                Multiplication multiplication = new Multiplication();
                int result = multiplication.multiply(10, 2);
                out.println(result);

                try{
                    Thread.sleep(3000);
                }catch(InterruptedException interruptedException){
                    interruptedException.printStackTrace();
                }

            }

    }
}
