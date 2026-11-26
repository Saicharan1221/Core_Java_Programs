import static java.lang.System.out;
import java.util.Scanner;

class Assignment7Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter Table number : ");
		int n=sc.nextInt();

		for(int i=1;i<=10;i++) {
		out.println(n+"X"+i+"="+n*i);
		}
	}
}
