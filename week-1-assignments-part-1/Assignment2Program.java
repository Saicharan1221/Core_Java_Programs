import static java.lang.System.out;
import java.util.Scanner;

class Assignment2Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter a Number1 : ");
		int num1=sc.nextInt(); 
		out.print("Enter a Number2 : ");
		int num2=sc.nextInt();
		out.print("Enter a Number3 : ");
		int num3=sc.nextInt();
		
		if(num1 == num2 && num2 == num3) {
                out.print("All numbers are equal.");
		}else if(num1>num2 && num1>num3) {
			out.print(num1+" is the largest number.");
		}else if(num2>num1 && num2>num3) {
			out.print(num2+" is the largest number.");
		}else {
			out.print(num3+" is the largest number.");	
		}	

	}
}
