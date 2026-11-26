import static java.lang.System.out;
import java.util.Scanner;

class Assignment4Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.println("Enter a Year : ");
		int year=sc.nextInt(); 
		if((year%400 == 0 || (year%4==0 && year%100!=0))) {
			out.println(year+" is a leap year."); 	
		} else {
			out.println(year+" is Not a leap year.");
		}
	}
}
