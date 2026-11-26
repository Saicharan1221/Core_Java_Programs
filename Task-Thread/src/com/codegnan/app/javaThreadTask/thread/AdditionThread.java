package com.codegnan.app.javaThreadTask.thread;

import com.codegnan.app.javaThreadTask.mathematics.Addition;

import static java.lang.System.out;
// USING THE   EXTENDS THE THREAD  WE WILL  CREATING THE THREAD
public class AdditionThread extends  Thread{
    String threadName;
    public AdditionThread(){
        setName("ADD THREAD");
        threadName=getName();
        out.println(threadName+"Created.");
    }

    @Override
    public void run(){
        out.println(threadName+" Start Running");

        for(int i=1;i<=5;i++){
            Addition addition =  new Addition();
            int result = addition.add(10,2);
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
