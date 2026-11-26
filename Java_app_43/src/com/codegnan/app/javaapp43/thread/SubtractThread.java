package com.codegnan.app.javaapp43.thread;

import com.codegnan.app.javaapp43.mathematics.Subraction;

import static java.lang.System.out;

public class SubtractThread extends Thread{
    String subThreadName;
    public SubtractThread(){
        super("SUBTHREAD");

        subThreadName=getName();
        out.println(subThreadName+"Created");
    }
    @Override
    public void run(){
        out.println(subThreadName+" Started running...");
        for(int i=1;i<=5;i++) {
            Subraction subraction = new Subraction();
            int result = subraction.subtract(10, 2);
            //out.println(result);
            out.println(subThreadName+" Perform Task "+result);

            try{
                Thread.sleep(3000);
            }catch(InterruptedException interruptedException){
                interruptedException.printStackTrace();
            }

        }
        out.println(subThreadName+" end runing...");

    }
}
