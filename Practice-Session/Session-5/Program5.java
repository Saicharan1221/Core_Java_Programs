import static java.lang.System.out;
import java.util.Scanner;
public class Program5{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the Number of Questions: ");
		int n=sc.nextInt();

		int correct=0;
		int wrong=0;
		for(int i=0;i<n;i++) {
			out.println("Student marks by , Press 1 to correct  OR  Press 0 to wrong   : ");
			int marks=sc.nextInt();
			if(marks == 1) {
				correct++;
			}else{
				wrong++;
			}
		}
		
		out.println("Correct answer are  :"+correct+" out of "+n);
		out.println("Correct wrong are  :"+wrong+" out of "+n);
	}
	
}