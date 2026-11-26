package com.codegnan.app.javaThreadTask.thread;

import com.codegnan.app.javaThreadTask.mathematics.Addition;
import com.codegnan.app.javaThreadTask.mathematics.Multiplication;

import static java.lang.System.out;
//  USING   " EXTENDS THREAD "  METHOD  CREATING  THREAD
public class MultiplicationThread extends  Thread {
    String threadName;
    public MultiplicationThread(){
        //setName("MULTIPLICATION THREAD");
        // USING THE SUPER KEY WORD METHOD
        super("MULTIPLICATION THREAD");
        threadName=getName();
        out.println(threadName+"Created.");
    }

    @Override
    public void run(){
        out.println(threadName+" Start Running");

        for(int i=1;i<=5;i++){
            Multiplication multiplication =  new Multiplication();
            int result = multiplication.multiply(10,2);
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
