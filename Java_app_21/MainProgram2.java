package college.program;
import college.entity.Course;
import static java.lang.System.out;
public class MainProgram2{
	public static void main(String[] args){
		//Course course = new Course(101,"Bachelor of Computer Application",10);
		
		Course course = new Course(101,"Bachelor of Computer Application",10);
		Course course2 = new Course(102,"Bachelor of Computer Science",12);
		
		/*Course course = new Course();
		course.setId(101);
		course.setName("Bachelor of Computer Application");
		course.setDuration(3);*/
		
		
		int courseId=course.getId();
		out.println("Course ID  : "+courseId);
		String courseName=course.getName();
		out.println("Course Name  : "+courseName);
		int courseDuration=course.getDuration();
		out.println("Course getDuration  : "+courseDuration);
		
		out.println();
		
		 courseId=course2.getId();
		out.println("Course ID  : "+courseId);
		courseName=course2.getName();
		out.println("Course Name  : "+courseName);
		courseDuration=course2.getDuration();
		out.println("Course getDuration  : "+courseDuration);
		
		
	}
	
}