import static java.lang.System.out;
import java.util.Scanner;

class Assignment5Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
                out.println(""" 
			enter 1,for Monday ,
                	enter 2 , for Tuesday,
			enter 3 , for Wednesday,
			enter 4 , for Thursday,
			enter 5 , for Friday,
			enter 6 , for Saturday,
			enter 7 , for sunday, """);

		out.print("Enter a Number : ");
		int day=sc.nextInt();

		if(day==1) {
		out.println("Monday");
		} else if(day==2) {
   		out.println("Tuesday");
		} else if(day==3) {
                out.println("Wednesday");
                } else if(day==4) {
                out.println("Thursday");
		} else if(day==5) {
		out.println("Friday");
		} else if(day==6) {
		out.println("Saturday");
		} else if(day==7) {
		out.println("Sunday");
		} else {
                out.println("Invalid day ");
		}
                
	}
			
}
