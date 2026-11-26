import java.util.Scanner;
import static java.lang.System.out;
class Program15 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		out.println("1. Standard");
        out.println("2. Deluxe");
        out.println("3. Suite");

        out.print("Enter room type: ");
        int roomType = sc.nextInt();

        out.print("Enter number of days: ");
        int days = sc.nextInt();
		int price=0;
		
		if(roomType==1) {
			price=1000;
			
		}else if(roomType==2){
			price=2000;
		}else if(roomType==3){
			price=3500;
		}else{
			out.println("Invalid RoomType ");
		}
		
		  int totalBill = price * days;

        System.out.println("Total Bill = " + totalBill);
	}

}	