import java.util.Scanner;
import static java.lang.System.out;
class Program17 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.println("Traffic Signals");
        out.println("1. R -> Stop");
        out.println("2. Y -> Ready");
        out.println("3. G -> Go");


        out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                out.println("STOP");
                break;

            case 2:
                out.println("READY");
                break;

            case 3:
                out.println("GO");
                break;

           
            default:
                out.println("Invalid choice");
        }

		
		
		
	}
	
}