package com.codegnan.app.javaThreadTask.thread;

import com.codegnan.app.javaThreadTask.mathematics.Addition;
import com.codegnan.app.javaThreadTask.mathematics.Division;

import static java.lang.System.getenv;
import static java.lang.System.out;
//  USING THE  RUNNABLE INTERFACE WE  NOT CREATING THE THREAD DIRECTLY BUT  WHICH  MAKE THE THREAD BY RUN METHOD
public class DivisionThread  implements  Runnable{
   String threadName;
   public DivisionThread(String threadName){
       this.threadName=threadName;
       out.println(threadName+" RUNNABLE Created.");
   }
   @Override
    public void run(){
       out.println(threadName+" Start Running");

       for(int i=1;i<=5;i++){
           Division division =  new Division();
           int result = division.division(10,2);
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
