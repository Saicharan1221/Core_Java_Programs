import java.util.Scanner;
import static java.lang.System.out;
class Program14 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		out.print("enter the  parking hours: ");
		int hours=sc.nextInt();
		int fee=0;
		
		
		if(hours<=2) {
			fee=fee*30;
			out.println("Parking Charges 30 per Hour"+fee);
		}else if(hours<=5){
			fee=fee*20;
			out.println("Parking Charges 20 per Hour"+fee);
		}else {
			fee = (2 * 30) + (3 * 20) + ((hours - 5) * 10);
			out.println("Parking Charges "+fee);
		}
	}

}	