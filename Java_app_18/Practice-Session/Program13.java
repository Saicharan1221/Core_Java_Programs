import java.util.Scanner;
import static java.lang.System.out;
class Program13 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		out.print("enter the  Rating: ");
		long rating=sc.nextLong();
		
		
		
		if(rating >0 && rating<=3) {
			out.println("No Hike");
		}else if(rating > 3 && rating <4){
			out.println("Salary Hike of 10% ");
		}else if(rating>=4 && rating <5 ){
			out.println("Salary Hike of 20% ");
		}else if(rating > 5){
			out.println("Salary Hike of 30%");
		}else {
			out.println("Not Valid rating");
		}
	}

}	