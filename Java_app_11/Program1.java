package mainprogram;
import  mathematics.Square;
import static java.lang.System.out;
import java.util.*;
class Program1{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		out.print("Enter the value :");
		double value=sc.nextDouble();
		
		Square square=new Square(value);
		square.calculationArea();
		
		square.calculationPerimeter();
		
		
		
		
	}
}	