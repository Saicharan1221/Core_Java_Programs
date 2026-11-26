package university.program;
import university.operations.CourseOperations;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		CourseOperations courseOperations = new CourseOperations();
		out.println("couses offered by university : ");
		String[] courses=courseOperations.getCourses();
		for(String courseName : courses){
			out.println(courseName);
		}
		out.println();
		
		String[] studentCodes={
			"S001",
			"S002",
			"S003",
			"S004",
			"S005",
		};
		
		boolean areStudentEnrolled=courseOperations.addBcaEnrollments("S001","S002","S003","S004","S005");
		out.println("is student enrolled ? : "+areStudentEnrolled);
		
		//boolean areStudentEnrolled = courseOperations.addBcaEnrollments(studentCodes);
		//out.println("is student enrolled ? : "+areStudentEnrolled);

		
		//boolean areStudentEnrolled=courseOperations.addBcaEnrollments(new String[] {"S001","S002","S003","S004","S005"});
		//boolean isStudentEnrolled = courseOperations.addBcaEnrollment("S001");
		//out.println("is student enrolled ? : "+isStudentEnrolled);
		
		/*isStudentEnrolled = courseOperations.addBcaEnrollment("S002");
		out.println("is student enrolled ? : "+isStudentEnrolled);
		isStudentEnrolled = courseOperations.addBcaEnrollment("S003");
		out.println("is student enrolled ? : "+isStudentEnrolled);
		isStudentEnrolled = courseOperations.addBcaEnrollment("S004");
		out.println("is student enrolled ? : "+isStudentEnrolled);
		isStudentEnrolled = courseOperations.addBcaEnrollment("S005");
		out.println("is student enrolled ? : "+isStudentEnrolled);
		isStudentEnrolled = courseOperations.addBcaEnrollment("S006");
		out.println("is student enrolled ? : "+isStudentEnrolled);*/
		
		out.println();
		out.println("list of enrolled students in BCA Course:");
		
		
		String[] bcaCourseEnrollments = courseOperations.getbcaCourseEnrollements();
		for(String studentCode : bcaCourseEnrollments) {
			out.println(studentCode);
		
		}
	}
}	