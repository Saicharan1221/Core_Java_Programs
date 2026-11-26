import java.util.Scanner;
import static java.lang.System.out;
class Program18{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Customer Support");
        out.println("1. Billing ");
        out.println("2. Technical Support");
        out.println("3. Complaint");
        out.println("4. Feedback");

        out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                out.println("Billing");
                break;

            case 2:
                out.println("Technical Support");
                break;

            case 3:
                out.println("Complaint");
                break;

            case 4:
                out.println("Feedback");
                break;

            default:
                out.println("Invalid choice");
        }

		
		
		
	}
	
}