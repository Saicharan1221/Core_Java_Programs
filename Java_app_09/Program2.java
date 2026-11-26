package mainprogram;
import studentOperations.StudentDetails;
import static java.lang.System.out;
import java.util.*;
class Program2{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		out.print("Do you required student detail : ");
		String required=sc.next();
		if(required.equals("yes")) {
		
		out.print("Enter the No of Student : ");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			
		out.println("enter the roll number:");
		int rollNumber =sc.nextInt();
		sc.nextLine();
		out.print("enter the student name:");
		String name=sc.nextLine();
		
		out.print("enter the email address:");
		String email=sc.nextLine();
		
		out.print("enter the mobile address:");
		String  mobile=sc.nextLine();
		
		
		StudentDetails studentObject =new StudentDetails();
		studentObject.studentrollNumber=rollNumber;
		studentObject.studentName=name;
		studentObject.studentEmailAddress=email;
		studentObject.studentMobileNumber=mobile;
		
		studentObject.printStudentData();
		
		if(required.equals("yes")){
			out.print("Do you really required  the student detail : ");
		required="yes";
		}else {
			
			required="no";
		}
		
		
		}
		}else{
		out.print("Not Required ");
		}
		

	}
}	