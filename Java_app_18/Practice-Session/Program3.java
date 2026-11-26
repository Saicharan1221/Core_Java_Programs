import java.util.Scanner;
import static java.lang.System.out;
class Program3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Electricity Bill : ");
		int electricityBill=sc.nextInt();
		
		if(electricityBill>5000) {
			int discount =(electricityBill/100)*10;
			out.println("the  Electricity Bill : "+ electricityBill);
			out.println("Available 10% Discount : "+ discount);
			out.println("Final Amount to PAY: "+ (electricityBill-discount));
			
		}else{
		   out.println("the  Electricity Bill : "+ electricityBill);
		   out.println("No Discount Available ");
		   out.println("Final Amount to PAY: "+ electricityBill);
		}
		  
	}

}	