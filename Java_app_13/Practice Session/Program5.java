import java .util.*;
import static java.lang.System.out;

class Program5{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	out.println("Enter the num : ");
	int n=sc.nextInt();
	int res=1;
	int a=n;
	for(int i=0;i<=a;i++){
		if(n>0){
		res*=n;
		
		n--;
		}else{
			break;
		}	

	}
	out.println("Factorial of num :"+res);
	
	}
}
	

	