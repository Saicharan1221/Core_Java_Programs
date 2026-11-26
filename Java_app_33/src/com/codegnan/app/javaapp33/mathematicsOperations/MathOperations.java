package com.codegnan.app.javaapp33.mathematicsOperations;

import com.codegnan.app.javaapp33.mathematics.Addition;

import static java.lang.System.out;

public class MathOperations {
    public double num1;
    public double num2;

    public MathOperations(double num1,double num2){
        this.num1=num1;
        this.num2=num2;
    }


    public MathOperations(){

    }

    public void performAddition(Addition addition){
        out.println("1st number : "+num1);
        out.println("2nd number : "+num2);
        //double result=addition.add(num1,num2);
        //out.print("Result : "+result);
        double result=addition.add();
        out.print("Result : "+result);


    }
}
