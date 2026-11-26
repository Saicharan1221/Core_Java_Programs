import static java.lang.System.out;
import java.util.Scanner;

class Assignment8Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter  number : ");
		int num=sc.nextInt();
		int temp=num;
		int rem=0;
		int rev=0;
		int count=0;
		int sum=0;
		while(temp!=0) {
		int q=temp/10;
		rem=temp%10;
		rev=(rev*10)+rem;
                count++;
		sum+=rem;
		temp=q;
		}
              	out.println("Number of digits : "+count);
		out.println("Sum of digits : "+sum);
		out.println("Reversed number: : "+rev);
		


	}
}
