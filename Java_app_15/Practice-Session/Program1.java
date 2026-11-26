import static java.lang.System.out;
import java.util.Scanner;
class Program1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.println("Enter the number : ");
		int n=sc.nextInt();
		int temp=n;
		int maxValue=0;
		while(temp>0){
			
			int res=temp%10;
			if(res>maxValue){
				maxValue=res;
			}
			temp=temp/10;
		}
		
		out.println("Larget digit in a Number : "+maxValue);
		
	}
}
			
			
			
			
		
