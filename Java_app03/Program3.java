import static java.lang.System.out;
import java.util.Scanner;

class Program3{
	public static void main(String[] args){
		var sc=new Scanner(System.in);
		out.print("Enter a Number : ");
		var a=sc.nextInt(); 
                var s1=a>0;
		out.println(s1);
  		var s2=a<0;
		out.println(s2);
		var s3=a==0;
		out.println(s3);
		var rem=a%2;
                var outputText="";
                 
		if(s1 || s2 ) {
		   outputText = (s1) ? "Its is Positive Number" : "Its is Negative Number";
		   
                   outputText += (rem==0) ? "Its is Even Number" : "Its is Odd Number";
                        
		}else{
                      outputText =" The number is Zero";
                }
               out.print(outputText);

	}
}
