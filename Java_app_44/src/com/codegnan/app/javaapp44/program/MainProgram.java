package com.codegnan.app.javaapp44.program;

import com.codegnan.app.javaapp44.operations.TokenGenerator;
import com.codegnan.app.javaapp44.thread.*;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){
        TokenGenerator tokenGenerator=new TokenGenerator();

         new CounterAThread(tokenGenerator).start();
         new CounterBThread(tokenGenerator).start();
         new AdditionThread(tokenGenerator).start();


       /* out.println("main method started.");
        out.println("main method running...");

        AdditionThread additionThread =  new AdditionThread();
        additionThread.start();
        String threadName = additionThread.getName(); // defaut Name  we are getting
        out.println(threadName + "started.");


        MultiplicationThread multiplicationThread=new MultiplicationThread();
        multiplicationThread.start();
        String mulThreadName=multiplicationThread.getName();
        out.println(mulThreadName + "started.");

        DivisionThread divisionThread=new DivisionThread();
        divisionThread.start();
        String divThreadName=divisionThread.getName();
        out.println(divThreadName+" started.");

        SubtractThread subtractThread = new SubtractThread();
        subtractThread.start();
        String subtractedName=subtractThread.getName();
        out.println(subtractedName+" Started.");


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
