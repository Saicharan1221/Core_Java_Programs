import java.util.Scanner;
import static java.lang.System.out;
class Program11 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		out.print("enter the Income : ");
		long income=sc.nextLong();
		long tax=0;
		
		
		if(income >0 &&income<=250000) {
			out.println("No Tax");
		}else if(income>250000 && income <= 500000){
			tax=(income/100)*5;
			out.println("income before tax : "+income+" income after 5% of Tax  : "+ (tax-income));
		}else if(income>500000 && income <= 1000000){
			tax=(income/100)*20;
			out.println("income before tax : "+income+" income after 20% of Tax  : "+ (tax-income));
		}else{
			tax=(income/100)*30;
			out.println("income before tax : "+income+" income after 30% of Tax  : "+ (tax-income));
		}	
	}

}	