import static java.lang.System.out;
import java.util.Scanner;

class Assignment6Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
                out.print("Enter num1 : ");
		int num1=sc.nextInt();
                out.print("Enter num2 : ");
		int num2=sc.nextInt();
                out.println(""" 
			enter + for addition ,
			enter - for subtraction ,
			enter * for multiplication ,
			enter / for division ,
			entert % for remainder , """);

		out.print("Enter a Operation : ");
		char operation=sc.next().charAt(0);

		if(operation=='+') {
		out.println("addition : " + (num1+num2));
		}else if(operation=='-') {
		out.println("subtraction : "+(num1-num2));
		}else if(operation=='*') {
		out.println("multiplication : "+(num1*num2));
		}else if(operation=='/') {
			if(num2!=0) {
			out.println("division : "+(num1/num2));
			}else {
			out.println("Not divisible by Zero");
			}
		}else if(operation=='%') {
			if(num2!=0) {
			out.println(" remainder : "+(num1%num2));
			}else {
			out.println("Cannot find the remainder when dividing by zero.");
			}
		} else {
		out.println("Invalid Operation");   
		} 
	}
			
}
