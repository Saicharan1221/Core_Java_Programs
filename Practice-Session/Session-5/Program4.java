import static java.lang.System.out;
import java.util.Scanner;
public class Program4{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the Number of Employees: ");
		int n=sc.nextInt();

		long max=0;
		long min=0;
		for(int i=0;i<n;i++) {
			out.println("Enter the Salary : ");
			long salary=sc.nextInt();
			min=salary;
			if(max<salary) {
				max=salary;
			}else if(min<salary){
				min=salary;
			}
		}
		
		out.println("Higest salary :"+max);
		out.println("Lowest salary:"+min);
	}
	
}