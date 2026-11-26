import static java.lang.System.out;
import java.util.Scanner;
public class Program6{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the Number Matches: ");
		int n=sc.nextInt();
		int total=0;
		int average=0;
		int highest=0;
		
		for(int i=1;i<=n;i++) {
			out.println("Enter the runs : ");
			int runs=sc.nextInt();
			if(highest<runs) {
				highest=runs;
			}
			total+=runs;
			average=total/i;
			
			
			
		}
		
		out.println("Total runs  :"+total);
		out.println("Average runs  :"+average);
		out.println("highest score  :"+highest);
		
		
	}
	
}