import java.util.Scanner;
import static java.lang.System.out;
class Program8 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Salary : ");
		long salary=sc.nextLong();
		out.print("enter the Credit Score : ");
		int  creditScore=sc.nextInt();
		out.print("enter the Age : ");
		int  age=sc.nextInt();
		
		if(age>21) {
			out.println("Qualified with Age ");
			if(salary>=40000) {
				out.println("Qualified with Salary ");
				if(creditScore>=750){
					out.println("Qualified with All requirements");
					out.println("Successfully Credit Card got Approved");
				}
			}
		
		}else{
			out.println("Credit Card Not Approved");
		}
		  
	}

}	