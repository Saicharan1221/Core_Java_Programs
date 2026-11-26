package college.program;
import college.course.CourseOperations;
import java.util.*;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		CourseOperations courseOperations = new CourseOperations();
		//courseOperations.displayCourses();
		
		courseOperations.createCourses(6);
		
		courseOperations.addCourses("BCA",0);
		courseOperations.addCourses("MCA",1);
		courseOperations.addCourses("BTECH",2);
		courseOperations.addCourses("MTECH",3);
		courseOperations.addCourses("BSC",4);
		courseOperations.addCourses("MSC",5);
		
		
		boolean isCourseFound=courseOperations.searchCourse("BBA");
		if(isCourseFound) {
			out.println("the course offered by the college,");
		}else {
			out.println("the course is NOT  offered by the college,");
		}
		
		boolean isCourseRemoved=courseOperations.removeCourse("BSC");
		if(isCourseRemoved) {
			out.println("the course removed by the college,");
		}else {
			out.println("the course is NOT  removed by the college,");
		}
		boolean isCourseReplaced=courseOperations.replaceCourse("BSC" , "MPC");

		if(isCourseReplaced) {
			out.println("the course Replaced by the college,");
		}else {
			out.println("the course is NOT  Replaced by the college,");
		}
		courseOperations.displayCourses();
		
	}
}	