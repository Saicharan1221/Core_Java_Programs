package studentOperations;
import static java.lang.System.out;
public class StudentDetails {		
	public int  studentrollNumber;
	public String studentName;
	public String studentEmailAddress;
	public String studentMobileNumber;
	
	public void printStudentData(){
		out.println("Student RollNumber : "+studentrollNumber);
		out.println("Student Name : "+studentName);
		out.println("Student EmailAddress : "+studentEmailAddress);
		out.println("Student MobileNumber : "+studentMobileNumber);
		
	}
	
		
}