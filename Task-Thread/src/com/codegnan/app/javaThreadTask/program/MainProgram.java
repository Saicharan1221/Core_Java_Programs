package com.codegnan.app.javaThreadTask.program;

import com.codegnan.app.javaThreadTask.thread.AdditionThread;
import com.codegnan.app.javaThreadTask.thread.DivisionThread;
import com.codegnan.app.javaThreadTask.thread.MultiplicationThread;
import com.codegnan.app.javaThreadTask.thread.SubtractThread;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){

        out.println("main method started.");
        out.println("main method running...");

        // USING extends Thread METHOD
        AdditionThread additionThread =  new AdditionThread();
        additionThread.start();
        String threadName = additionThread.getName(); // defaut Name  we are getting
        out.println(threadName + "started.");


        MultiplicationThread multiplicationThread=new MultiplicationThread();
        multiplicationThread.start();
        String mulThreadName=multiplicationThread.getName();
        out.println(mulThreadName + "started.");



        //USING RUNNABLE INTERFACE
        String divthreadName="DIVISION THREAD";
        DivisionThread divisionThread=new DivisionThread(divthreadName);
        Thread thread1=new Thread(divisionThread,divthreadName); //  THIS IS  ONE WAY TO  REGISTER THE RUNNABLE INTERFACE IN TO THREAD
        thread1.start();
        divthreadName=thread1.getName();
        out.println(divthreadName+" started.");

        String subthreadName="SUBTRACT THREAD";
        SubtractThread subtractThread = new SubtractThread(subthreadName);
        Thread thread2 = new Thread(subtractThread);
        thread2.setName(subthreadName); //  THIS IS  OTHER  WAY TO  REGISTER THE RUNNABLE INTERFACE IN TO THREAD
        thread2.getName();
        subthreadName=thread2.getName();
        out.println(subthreadName+" Started.");


        try {
            Thread.sleep(25000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        out.println("main method running...");
        out.println("main method ended.");

        /*Addition addition =new Addition();
        Division division =new Division();
        Multiplication multiplication = new Multiplication();
        Subraction subraction = new Subraction();*/

        /*AdditionThread additionThread=new AdditionThread();
        additionThread.start();
        MultiplicationThread multiplicationThread=new MultiplicationThread();
        multiplicationThread.start();

        SubtractThread subtractThread=new SubtractThread();
        subtractThread.start();

        DivisionThread divisionThread=new DivisionThread();
        divisionThread.start();*/



       /* int addResult=addition.add(10,2);
        out.println(addResult);
        int divisionRes=division.division(10,2);
        out.println(divisionRes);
        int mulResult=multiplication.multiply(10,2);
        out.println(mulResult);
        int subRes=subraction.subtract(10,2);
        out.println(subRes);*/

    }
}
