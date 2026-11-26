import java.util.Scanner;
import static java.lang.System.out;
class Assignment4Program{
	public static void main(String[] rags) {
		Scanner sc=new Scanner(System.in);
		out.print("Enter Starting number : ");
		int startNum=sc.nextInt();
		out.print("Enter Ending number : ");
		int endNum=sc.nextInt();
		int c=0;
		out.print("Armstrong Numbers : ");
		if(startNum > 0 && endNum > 0) {
			for(int i=startNum ;i<=endNum;i++) {
				int temp=i;
				int len=0;
				if(temp==0) {
					len=1;
				} else {
					while(temp!=0) {
					len++;
					temp=temp/10;
					
					}
				}
				temp=i;
				int sum=0;

				while(temp!=0) {
					int digit=temp%10;
					int pow=1;
					for(int k=1;k<=len;k++) {
						pow=pow*digit;
					}
				sum=sum+pow;
				temp=temp/10;
				}
			
				if(sum==i) {
					out.print(i+" ");
					c++;
				}
					
			}
		}
		out.println("Number of Armstrong numbers: "+c);
		
 
				
			
	}
}