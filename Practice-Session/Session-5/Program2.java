import static java.lang.System.out;
import java.util.Scanner;
public class Program2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();

		int totalBill=0;
		for(int i=0;i<n;i++) {
			out.println("Enter the Product Price : ");
			int price=sc.nextInt();
			totalBill+=price;	
		}
		
		out.println("Total Bill :"+totalBill);
	}
	
}