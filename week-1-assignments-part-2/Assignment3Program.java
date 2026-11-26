import java.util.Scanner;
import static java.lang.System.out;
class Assignment3Program{
	public static void main(String[] rags) {
		Scanner sc=new Scanner(System.in);
		out.print("Enter Starting number : ");
		int startNum=sc.nextInt();
		out.print("Enter Ending number : ");
		int endNum=sc.nextInt();
		int count=0;
		int sum=0;
		out.print("Prime Numbers : ");
		if(startNum < endNum) {

			for(int i=startNum ;i<=endNum;i++) {
				int c=0;
				for(int j=1;j<=i;j++) {
					if(i%j==0) {
						c++;
					}
				}
				if(c==2) {
					out.print(i+" ");
					count++;
					sum+=i;
				}
			}
		out.println();
		out.println("Number of primes: "+count);
		out.println("Sum of primes: "+sum);
		}
		
			
	}
}