import java.util.Scanner;
import static java.lang.System.out;
class Program5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Vechile Speed : ");
		int speed=sc.nextInt();
		
		if(speed>80) {
			out.println("Overspeeding Fine");
		
		}else{
			out.println("Drive Safely ");
		}
		  
	}

}	