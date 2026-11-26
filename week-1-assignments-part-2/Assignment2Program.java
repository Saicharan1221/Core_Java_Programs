import java.util.Scanner;
import static java.lang.System.out;
class Assignment2Program{
	public static void main(String[] rags) {
		Scanner sc=new Scanner(System.in);
		out.print("Enter Age : ");
		int age=sc.nextInt();
		out.print("Enter Monthly Income : ");
		long income=sc.nextLong();
		out.print("Enter Credit score : ");
		int score=sc.nextInt();
		out.print("Enter Existing EMI : ");
		long exitEmi=sc.nextLong();
		out.print("Enter Proposed EMI : ");
		long proEmi=sc.nextLong();

		if(age >=21 && age <= 60 && score >= 650 && income >= 25000) {
			long subIncome = income*40/100;
			
			if( exitEmi+proEmi <= subIncome ) {
				double combined = ((double)(exitEmi+proEmi)/income)*100;
				combined = Math.round(combined * 100.0) / 100.0;
				out.println("Combined EMI percentage: "+combined+"%");
				out.println("Loan status: Eligible");
			}

			if( score > 750 ) {
				out.println("Applicable annual interest rate: 8.5%");
			}else if(score >= 700 && score < 750) {
				out.println("Applicable annual interest rate: 10.0%");
			}else if(score >=650 && score < 700) {
				out.println("Applicable annual interest rate: 12.0%");
			}
		}

	}
}