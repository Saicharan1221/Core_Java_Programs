import static java.lang.System.out;
import java.util.Scanner;

class Assignment3Program{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		out.print("Enter a Marks : ");
		int marks=sc.nextInt();
		if(marks>=90 && marks<=100) {
			out.print("You have got grade A.");
		} else if(marks>=80 && marks <=89) {
			out.print("You have got grade B.");
		} else if(marks>=70 && marks <=79) {
			out.print("You have got grade C.");
		} else if(marks>=60 && marks<=69) {
			out.print("You have got grade D.");
                } else if (marks < 60) {
			out.print("You have got grade F");
                } else if (marks > 100 || marks < 0 ) {
			out.print("Invalid markS");
		}
 
		
	}
}
