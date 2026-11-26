package com.codegnan.app.javaapp25.mathematics;
import static java.lang.System.out;
public class Division {
	public double divide(int value1 ,int value2) {
		out.println("divide methode started");
		
		out.println("Value 1 :"+value1);
		out.println("Value 2  :"+value2);
		
		double result=0;
		
		try{
			result=value1/value2;
		}catch(ArithmeticException arithmeticException) {
			
		}
		
		
		out.println("divide  value1/value2 result : "+result);
		out.println("divide methode Ended");
		return result;
	}	
		
	/*public double divide(int value1 ,int value2) {
		out.println("divide methode started");
		out.println("Value 1 :"+value1);
		out.println("Value 2  :"+value2);
		
		double result=value1/value2;
		out.println("divide  value1/value2 result : "+result);
		out.println("divide methode Ended");
		return result;
		
	}*/
	/*public double divide(int value1 ,int value2) {
		double result=value1/value2;
		return result;
		
	}*/
		
}