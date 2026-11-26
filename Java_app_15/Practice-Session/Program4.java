import static java.lang.System.out;
import java.util.Scanner;
class Program4{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.println("Enter the number : ");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
	    int product=1;
		while(temp>0){
			sum+=temp%10;
			product*=temp%10;
			temp=temp/10;
		}
		if(sum==product){
			out.println("Number is SPY ");
		}else{
			out.println("Number is Not SPY");
		}
		
	}
}