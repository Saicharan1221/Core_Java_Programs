package com.codegnan.app.javaapp25.program;
import com.codegnan.app.javaapp25.mathematics.Division;

import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		out.println("Main methode started ");
		Division division = new Division();
		double diviResult=division.divide(10,0);
		out.println(diviResult);
		out.println("Main methode Ended ");
	}
	
}                                                                                