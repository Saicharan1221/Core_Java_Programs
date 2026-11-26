import static java.lang.System.out;
import java.util.Scanner;
class Program2{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.println("Enter the number : ");
		int n=sc.nextInt();
		int temp=n;
		int count=0;
		while(temp>0){
			count++;
			temp=temp/10;
			
		}
		
		out.println("Count of  digit in a Number : "+count);
		
	}
}
			
			
			
			
		
