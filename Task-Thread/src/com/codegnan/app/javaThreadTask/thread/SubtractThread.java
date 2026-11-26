package com.codegnan.app.javaThreadTask.thread;

import com.codegnan.app.javaThreadTask.mathematics.Division;
import com.codegnan.app.javaThreadTask.mathematics.Subraction;

import static java.lang.System.out;

public class SubtractThread implements Runnable{
    String threadName;
    public SubtractThread(String threadName){
        this.threadName=threadName;
        out.println(threadName+" RUNNABLE Created.");
    }
    @Override
    public void run(){
        out.println(threadName+" Start Running");

        for(int i=1;i<=5;i++){
            Subraction subraction =  new Subraction();
            int result = subraction.subtract(10,2);
            out.println(threadName+" Perform Task."+result);
        }

        try{
            Thread.sleep(3000);
        }catch(InterruptedException interruptedException){
            // interruptedException.printStackTrace();
            throw new RuntimeException(interruptedException);
        }

        out.println(threadName+"ended running ");

    }
}
