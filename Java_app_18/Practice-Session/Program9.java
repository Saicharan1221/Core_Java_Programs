import java.util.Scanner;
import static java.lang.System.out;
class Program9 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Experience : ");
		int experience=sc.nextInt();
		out.print("enter the Rating : ");
		float rating=sc.nextFloat();
		
		
		if(experience>=5) {
			if(rating>=4.5) {
				out.println("eligible For Promotion");
			}
		
		}else{
			out.println("Not eligible For Promotion ");
		}
		  
	}

}	