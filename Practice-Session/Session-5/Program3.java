import static java.lang.System.out;
import java.util.Scanner;
public class Program3{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the Number of Students: ");
		int n=sc.nextInt();

		int present=0;
		int absent=0;
		for(int i=0;i<n;i++) {
			out.println("Mark the Student Attendance , Press 1 to present OR  Press 0 to Absent   : ");
			int student=sc.nextInt();
			if(student == 1) {
				present++;
			}else{
				absent++;
			}
		}
		
		out.println("Total Number of students  are present :"+present);
		out.println("Total Number of students  are absent :"+absent);
	}
	
}