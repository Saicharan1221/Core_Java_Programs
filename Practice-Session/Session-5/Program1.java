import static java.lang.System.out;
import java.util.Scanner;
public class Program1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		int sum=0;
		for(int i=0;i<n;i++) {
			int amount=sc.nextInt();
			sum+=amount;	
		}
		
		out.println("Amount withdraw :"+sum);
	}
	
}