import static java.lang.System.out;
import java.util.Scanner;
class Program3{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.println("Enter the number : ");
		int n=sc.nextInt();
		int temp=n;
		int even=0;
	    int odd=0;
		while(temp>0){
			
			int res=temp%10;
			if(res%2==0){
				even++;
			}else{
				odd++;
			}
			temp=temp/10;
		}
		
		out.println("Count of even  digit in a Number : "+even);
		out.println("Count of odd  digit in a Number : "+odd);
		
	}
}
			
			
			
			
		
