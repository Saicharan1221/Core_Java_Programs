import static java.lang.System.out;
import java.util.Scanner;
public class Program8{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the electricity units  for number of months: ");
		int n=sc.nextInt();
		int total=0;
		int average=0;

		
		for(int i=1;i<=n;i++) {
			out.println("Enter the runs : ");
			int units=sc.nextInt();
			total+=units;
			average=total/i;
			out.println("Average of every month units  :"+average);
			
			
			
		}
		
		out.println("Total units  :"+total);
		out.println("Average units is  :"+average+"for the number of months"+n);

		
		
	}
	
}