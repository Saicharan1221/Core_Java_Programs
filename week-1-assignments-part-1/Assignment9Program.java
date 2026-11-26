import static java.lang.System.out;
import java.util.Scanner;

class Assignment9Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter number : ");
		int n=sc.nextInt();

		for(int i=1;i<=n;i++) {
			if(i%3!=0) {
				out.print(i+" ");
			}else {
				continue;
			}
		
		}
	}
}
