import java.util.Scanner;
import static java.lang.System.out;
class Assignment1Program{
	public static void main(String[] rags) {
		Scanner sc=new Scanner(System.in);
		out.print("Units consumed : ");
		int units=sc.nextInt();
		double sum=0;
		double fixedCharges=75.00;
		if(units > 0 && units<=100) {
			sum=units*1.50;
		}else if(units>100 && units <=200) {
			sum=(100*1.50)+((units-100)*2.50);
		}else if(units>200 && units <=500) {
			sum=(100*1.50)+(100*2.50)+((units-200)*4.00);

                }else if(units>500) {
                        sum=(100*1.50)+(100*2.50)+(300*4.00)+((units-500)*6.00);
		}
                double subCharges=(((sum+fixedCharges)/100)*5);
		double total=sum+fixedCharges+subCharges;
		out.println("Energy charge: Rs. "+sum);
                out.println("Fixed charge: Rs. "+fixedCharges);
		out.println("Surcharge: Rs. "+subCharges);
		out.println("Final bill: Rs. "+total);



	}
}