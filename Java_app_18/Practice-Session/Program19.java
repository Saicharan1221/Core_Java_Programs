import java.util.Scanner;
import static java.lang.System.out;
class Program19{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Language Departments");
        out.println("1. English ");
        out.println("2. Telugu");
        out.println("3. Hindi");


        out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                out.println("English");
                break;

            case 2:
                out.println("Telugu");
                break;

            case 3:
                out.println("Hindi");
                break;

    
            default:
                out.println("Invalid choice");
        }

		
		
		
	}
	
}