import java .util.*;
import static java.lang.System.out;

class Program6{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Enter the num : ");
		int n=sc.nextInt();
	
		for(int i=0;i<n;i++) {
			out.println(fib(i)+" ");
		}
	}
		public static int fib(int n){
			if(n<1){
				return n;
			}else {
				return Math.abs(fib(n-1)+fib(n-2));
			}
		}
	
}
	

	