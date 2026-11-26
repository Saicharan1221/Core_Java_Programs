import java.util.Scanner;
import static java.lang.System.out;
class Program4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		out.print("enter the Mobile Recharge Bill : ");
		int mobileRechargePack=sc.nextInt();
		
		if(mobileRechargePack>299) {
			out.println("Successfull Done Your Mobile  Recharge  with PACK of "+mobileRechargePack);
			out.println("Providing 2GB  Extra Data ");
			
		}else{
			out.println("Successfull Done Your Mobile  Recharge  with PACK of "+mobileRechargePack);
			out.println("Not Providing 2GB  Extra Data ");
		}
		  
	}

}	