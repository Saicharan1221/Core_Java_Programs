import java.util.Scanner;
import static java.lang.System.out;
class Program1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		/*out.print("enter the num1: ");
		int num1=sc.nextInt();
		out.println("enter the num2: ");
		int num2=sc.nextInt();"*/
		Addition obj=new Addition();
		byte num1=10;
		byte num2=20;
		/*int r1 = obj.addByter((byte)10,(byte)20);   
		out.println("result : "+r1);*/
		/*int byteResult = obj.addByter(num1,num2); // one type to call methods
		out.println("result : "+byteResult);
		
		long intResult=obj.addInt(10,20);  // onther  type of calling methods
		out.println("result : "+intResult);
		int shortResult=obj.addShort((short)10,(short)20);
		out.println("result : "+shortResult); // Doing the same operation with different methods.
		long longResult=obj.addLong(10,20);;
		out.println("result : "+longResult);
		
		double flaotResult =obj.addFloat( 10.23f,10.22f) ;
		out.println("float result : "+flaotResult);
		double doubleResult=obj.addDouble(10.23,10.27);
		out.println("doubleresult : "+doubleResult); */
		
		int byteResult = obj.add(num1,num2); // one type to call methods
		out.println("result : "+byteResult);
		
		long intResult=obj.add(10,20);  // onther  type of calling methods
		out.println("result : "+intResult);
		int shortResult=obj.add((short)10,(short)20); // Doing the same operation with only one method.
		out.println("result : "+shortResult);
		long longResult=obj.add(10,20);;
		out.println("result : "+longResult);
		
		double flaotResult =obj.add( 10.23f,10.22f) ;
		out.println("float result : "+flaotResult);
		double doubleResult=obj.add(10.23,10.27);
		out.println("doubleresult : "+doubleResult);
		
		

	}
}