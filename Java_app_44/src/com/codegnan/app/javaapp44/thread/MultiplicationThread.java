package com.codegnan.app.javaapp44.thread;

import com.codegnan.app.javaapp44.mathematics.Multiplication;

import static java.lang.System.out;

public class MultiplicationThread extends  Thread {
    String threadName;
    public MultiplicationThread(){
        super("MULTIPLICATION THREAD ");
        threadName=getName();
        out.println(threadName+"  created");
    }
    @Override
    public void run(){
        out.println(threadName + " started running...");

            for(int i=1;i<=5;i++) {
                Multiplication multiplication = new Multiplication();
                int result = multiplication.multiply(10, 2);
                out.println(threadName+"performing task "+result);

                try{
                    Thread.sleep(3000);
                }catch(InterruptedException interruptedException){
                    interruptedException.printStackTrace();
                }

            }

        out.println(threadName + " ended running...");

    }
}
