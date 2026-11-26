import java.util.Scanner;
import static java.lang.System.out;
class Program2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter age : ");
		int age=sc.nextInt();
		
		if(age>= 18) {
			out.println("Eligibil For Watching the of Movie 18+");
		}else{
		   out.println("Not Eligibil For Watching the of Movie 18+");
		}
		  
	}

}	