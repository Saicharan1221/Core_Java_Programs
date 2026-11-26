import java.util.Scanner;
import static java.lang.System.out;
class Program7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Order Amount : ");
		int amount=sc.nextInt();
		boolean isPremiumMember=false;
		
		if(amount>=500) {
			out.println("Free delivery is available");
			 isPremiumMember=true;
			if(isPremiumMember) {
				out.println("Customer is a premium member");
			}
		
		}else{
			out.println("Not available Free delivery , Delivery charge is ₹50. ");
		}
		  
	}

}	