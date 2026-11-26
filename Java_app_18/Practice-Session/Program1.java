import java.util.Scanner;
import static java.lang.System.out;
class Program1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter age : ");
		int age=sc.nextInt();
		out.print("enter salary : ");
		long salary=sc.nextInt();
		
		if(age>=21 &&  salary >= 25000) {
			out.println("Eligibil For Loan");
		}else{
		   out.println("Not Eligibil For Loan");
		}
		  
	}

}	