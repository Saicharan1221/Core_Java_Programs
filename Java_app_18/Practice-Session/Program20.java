import java.util.Scanner;
import static java.lang.System.out;
class Program20 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Choice Payment Mode");
        out.println("1. UPI");
        out.println("2. Debit Card");
        out.println("3. Credit Card");
		out.println("4. Net Banking");


        out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                out.println("UPI");
                break;

            case 2:
                out.println("Debit Card");
                break;

            case 3:
                out.println("Credit Card");
                break;
            case 4:
                out.println("Net Banking");
                break;

           
            default:
                out.println("Invalid choice");
        }

		
		
		
	}
	
}