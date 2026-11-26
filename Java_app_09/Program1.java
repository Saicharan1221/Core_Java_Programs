package main;
import operation.StudentOperations;
import static java.lang.System.out;
import java.util.*;
class Program1{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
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
		
		
		StudentOperations studentObject =new StudentOperations();
		studentObject.studentrollNumber=rollNumber;
		studentObject.studentName=name;
		studentObject.studentEmailAddress=email;
		studentObject.studentMobileNumber=mobile;
		
		studentObject.printStudentData();
		
		
		}
	
		
		
		
		

	}
}	