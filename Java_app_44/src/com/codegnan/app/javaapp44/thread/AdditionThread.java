package com.codegnan.app.javaapp44.thread;

import com.codegnan.app.javaapp44.mathematics.Addition;
import com.codegnan.app.javaapp44.operations.TokenGenerator;

import static java.lang.System.out;

public class AdditionThread extends  Thread{


    private TokenGenerator tokenGenerator;
    public AdditionThread(TokenGenerator tokenGenerator){
        this.tokenGenerator=tokenGenerator;
    }

    String threadName;



    public AdditionThread() {
        //setName("ADD THREAD");
        super("ADD THREAD");

        threadName = getName();
        out.println(threadName + " created.");
    }

    @Override
    public void run() {
        out.println(threadName + " started running...");

        for (int x = 1; x <= 5; x++) {
            Addition addition = new Addition();
            int addResult = addition.add(10, 2);
            out.println(threadName + " performing task: " + addResult);



            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

           /* try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }*/
        }

        out.println(threadName + " ended running...");
    }
    /*@Override
    public void run() {
        Addition addition = new Addition();
        int result = addition.add(10, 2);
        out.println(result);
    }*/

    /*public void run() {
        for(int i=1;i<=5;i++) {
            Addition addition = new Addition();
            int result = addition.add(10, 2);
            out.println(result);

            try{
              Thread.sleep(3000);
            }catch(InterruptedException interruptedException){
                interruptedException.printStackTrace();
            }

        }
    }*/


}
