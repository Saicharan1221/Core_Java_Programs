package com.codegnan.app.javaapp42.program;

import com.codegnan.app.javaapp42.mathematics.Addition;
import com.codegnan.app.javaapp42.mathematics.Division;
import com.codegnan.app.javaapp42.mathematics.Multiplication;
import com.codegnan.app.javaapp42.mathematics.Subraction;
import com.codegnan.app.javaapp42.thread.AdditionThread;
import com.codegnan.app.javaapp42.thread.DivisionThread;
import com.codegnan.app.javaapp42.thread.MultiplicationThread;
import com.codegnan.app.javaapp42.thread.SubtractThread;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args){

        /*Addition addition =new Addition();
        Division division =new Division();
        Multiplication multiplication = new Multiplication();
        Subraction subraction = new Subraction();*/

        AdditionThread additionThread=new AdditionThread();
        additionThread.start();
        MultiplicationThread multiplicationThread=new MultiplicationThread();
        multiplicationThread.start();

        SubtractThread subtractThread=new SubtractThread();
        subtractThread.start();

        DivisionThread divisionThread=new DivisionThread();
        divisionThread.start();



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
