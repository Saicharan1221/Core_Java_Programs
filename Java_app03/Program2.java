import static java.lang.System.out;
import java.util.Scanner;

class Program2{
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
              
                 
		if(s1 || s2 ) {
		    if(s1) {
                     out.println("Its is Positive Number");

		    }else {
                      out.println("Its is Neg Number  ");
                    }
		    if(a%2==0) {
                     out.println("Its is  an Even Number ");
		    }else {
                      out.println("Its is and an Odd Number ");
                    }
                
                        
		}else{
                      out.print("Please enter a number other then zero ");
                }


	}
}




approch 1 :

if(a>0) {
		    if(a%2==0) {
                     out.print("Its is Positive Number and an Even Number ");
		    }else {
                      out.print("Its is Positive Number and an Odd Number ");
                    }
                }else if(a<0) {
                        out.print("Please Enter a number Which non Negative");
		}else {
                      out.print("Please enter a number other then zero ");
                }







approach 2: 


if(s1==true ) {
		    if(a%2==0) {
                     out.print("Its is Positive Number and an Even Number ");
		    }else {
                      out.print("Its is Positive Number and an Odd Number ");
                    }
                }else if(s2==true) {
                    if(a%2==0) {
                     out.print("Its is neg Number and an Even Number ");
		    }else {
                      out.print("Its is neg Number and an Odd Number ");
                    }
                        
		}else{
                      out.print("Please enter a number other then zero ");
                }