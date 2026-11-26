import java .util.*;
import static java.lang.System.out;

class Program7{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Enter the num : ");
		int n=sc.nextInt();
			if(isPrime(n)){
				out.println("prime num :"+n);
			}else{
				out.println("not prime :"+n);
			}
	}
			public static boolean isPrime(int n){
				if(n<=2 && n>0) {
					return true;
				}
				
				for(int i=2;i<=Math.sqrt(n);i++){
					if(n%i==0){
							return false;
					}	
				}
				return true;
			}
			
}
	

	