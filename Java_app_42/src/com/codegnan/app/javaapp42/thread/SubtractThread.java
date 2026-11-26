package com.codegnan.app.javaapp42.thread;

import com.codegnan.app.javaapp42.mathematics.Multiplication;
import com.codegnan.app.javaapp42.mathematics.Subraction;

import static java.lang.System.out;

public class SubtractThread extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=5;i++) {
            Subraction subraction = new Subraction();
            int result = subraction.subtract(10, 2);
            out.println(result);

            try{
                Thread.sleep(3000);
            }catch(InterruptedException interruptedException){
                interruptedException.printStackTrace();
            }

        }

    }
}
