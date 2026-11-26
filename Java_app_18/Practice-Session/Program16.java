import java.util.Scanner;
import static java.lang.System.out;
class Program16 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("ATM SERVICES");
        out.println("1. Balance Enquiry");
        out.println("2. Cash Withdrawal");
        out.println("3. Deposit");
        out.println("4. Mini Statement");

        out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                out.println("Balance Enquiry selected");
                break;

            case 2:
                out.println("Cash Withdrawal selected");
                break;

            case 3:
                out.println("Deposit selected");
                break;

            case 4:
                out.println("Mini Statement selected");
                break;

            default:
                out.println("Invalid choice");
        }

		
		
		
	}
	
}