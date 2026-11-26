import static java.lang.System.out;
import java.util.Scanner;

class Program4{
	public static void main(String[] args){
		var sc=new Scanner(System.in);
		out.print("Enter a : ");
		var a=sc.nextInt();
		out.print("Enter b : ");
		var b=sc.nextInt();
		out.print("Enter operation : ");
		var oper=sc.next();
		var result=0;

		if(oper.equals("add")) {
 		result=a+b;
		}else if(oper.equals("sub")) {
		result=a-b;
		}else if(oper.equals("div")) {
		result=a/b;
		}else if(oper.equals("mul")) {
		result=a*b;
		}
		out.println("result : "+result);
	}
}















