import java.util.Scanner;
import static java.lang.System.out;
class Program2{
	public static void main(String[] args){
		byte num1=10;
		int num2=num1; //implict
		out.println(num1);
		out.println(num2);	
		
		int num3=130;
		byte num4=(byte)num3; //Explict
		out.println(num3);
		out.println(num4);
		
		float num5=10.123456789f;
		out.println(num5);
		double num6=10.123456789;
		out.println(num6);
		
		

}
}