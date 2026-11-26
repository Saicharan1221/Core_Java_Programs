package com.codegnan.app.javaapp33.program;

import com.codegnan.app.javaapp33.mathematics.Addition;
import com.codegnan.app.javaapp33.mathematicsOperations.MathOperations;

import java.util.Scanner;

import static java.lang.System.out;

public class MainProgram1 {
    public static void main(String[] args){
        var sc=new Scanner(System.in);
        out.print("enter number 1 :");
        double num1=sc.nextDouble();
        out.print("enter number 2 :");
        double num2=sc.nextDouble();

        //MathOperations mathOperations = new MathOperations(num1,num2);
        MathOperations mathOperations = new MathOperations();
        /*mathOperations.performAddition((value1,value2)->{
            return value1+value2;
        });*/
       // mathOperations.performAddition(()-> num1+num2);
        Addition addition=()->num1+num2;
        mathOperations.performAddition((addition));


    }


}