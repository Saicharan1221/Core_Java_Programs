import java .util.*;
import static java.lang.System.out;

class Program2{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	out.println("Enter the num : ");
	int n=sc.nextInt();
	int temp=0;
	int res=0;
	int m=n;
	
	while(n>0){
	temp=n%10;
	res=res*10+temp;
	n=n/10;
	
	}
	
	if(m==res){
		out.println("Palindrome ");
	}else {
		out.println("Not Palindrome");
		
	}
	
}
}
	

	