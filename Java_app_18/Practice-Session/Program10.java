import java.util.Scanner;
import static java.lang.System.out;
class Program10 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the marks : ");
		int marks=sc.nextInt();
		out.print("enter the Family Income : ");
		long income=sc.nextLong();
		
		
		if(marks>=90) {
			if(income>=300000) {
				out.println("eligible For Student Scholarship");
			}
		
		}else{
			out.println("Not eligible For Student Scholarship ");
		}
		  
	}

}	