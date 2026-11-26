import java .util.*;
import static java.lang.System.out;

class Program3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Enter the num : ");
		int n=sc.nextInt();
		int res=0;
		int m=n;
		int c=0;	
		while(m>0){
			m=m/10;	
			c++;
		}
		m=n;
		out.println("m : "+m);
		for(int i=0;i<=c;i++){	
			while(n>0){
				int temp=n%10;
				res+=Math.pow(temp,c);
				n=n/10;
			}
		}
		out.println("res :"+res);
	

	
		if(m==res){
			out.println("Amstrong Num ");
		}else {
			out.println("Not Amstrong");
		
		}
	
	}
}
	

	