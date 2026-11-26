import java.util.Scanner;
import static java.lang.System.out;
class Program6 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the 12th Marks : ");
		int marks=sc.nextInt();
		out.print("enter Entrance Exam Rank : ");
		int rank=sc.nextInt();
		
		if(marks>=60) {
			out.println("Qualified");
			if(rank<=1000) {
				out.println("Student Got the  admission");
			}
		
		}else{
			out.println("Application Rejected ");
		}
		  
	}

}	