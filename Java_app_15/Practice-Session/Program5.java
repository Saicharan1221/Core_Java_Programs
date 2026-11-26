import static java.lang.System.out;
import java.util.Scanner;
class Program5{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter the number1 : ");
		int num1=sc.nextInt();
		out.print("Enter the number2 : ");
		int num2 = sc.nextInt();
		int max=0;
		int res=0;
		if(num1<num2){
			for(int i=1;i<=num1;i++){
				if(num1%i==0){
				res=i;
				}
				
				if(res>max);
				{
				max=res;
				
				}
			}
			out.println("GCD : "+max);
		}else if(num1>num2) {
		for(int i=1;i<=num2;i++){
				if(num2%i==0){
				res=i;
				}
				
				if(res>max);
				{
				max=res;
				}
			}
			out.println("GCD : "+max);
			
		}
	
			
		
		
	}
}