package com.codegnan.app.javaapp44.thread;

import com.codegnan.app.javaapp44.mathematics.Division;

import static java.lang.System.getenv;
import static java.lang.System.out;

public class DivisionThread  extends Thread{
    String threadName;
    public DivisionThread(){
        super("DIVISION");

        threadName=getName();
        out.println(threadName +" Created.");
    }
    @Override
    public void run() {
        out.println(threadName +" Started running.");
        for(int i=1;i<=5;i++) {
            //out.println(t)
            Division division = new Division();
            int result = division.division(10, 2);
            out.println(threadName+" performing task "+result);

            try{
                Thread.sleep(3000);
            }catch(InterruptedException interruptedException){
                interruptedException.printStackTrace();
            }
    }
        out.println(threadName + " ended running...");
   /* @Override
    public  void run(){
         /*@Override
    public void run() {
        Addition addition = new Addition();
        int result = addition.add(10, 2);
        out.println(result);
    }*/
       /* @Override
        public void run() {
            for(int i=1;i<=5;i++) {
                Division division = new Division();
                int result = division.division(10, 2);
                out.println(result);

                try{
                    Thread.sleep(3000);
                }catch(InterruptedException interruptedException){
                    interruptedException.printStackTrace();
                }

            }*/

    }
}
