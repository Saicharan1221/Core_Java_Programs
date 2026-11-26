package com.codegnan.app.javaapp42.thread;

import com.codegnan.app.javaapp42.mathematics.Addition;
import com.codegnan.app.javaapp42.mathematics.Division;

import static java.lang.System.out;

public class DivisionThread  extends Thread{
   /* @Override
    public  void run(){
         /*@Override
    public void run() {
        Addition addition = new Addition();
        int result = addition.add(10, 2);
        out.println(result);
    }*/
        @Override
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

            }

    }
}
