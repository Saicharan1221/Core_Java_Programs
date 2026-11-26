import java.util.Scanner;
import static java.lang.System.out;
class Program1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter  1st num :");
		int firstNum=sc.nextInt();
		out.print("Enter 2nd num : ");
		int secNum=sc.nextInt();
		Mathematics object =new Mathematics(firstNum, secNum);
		
		int addResult = object.add();
		out.println("add Result : "+addResult);
		int divideResult=object.divide();
		out.println("div Result : "+divideResult);
		int subtractResult=object.subtract();
		out.println("sub Result : "+subtractResult);
		int mulResult=object.multiply();
		out.println("mul Result : "+mulResult);
		
		

	}
}