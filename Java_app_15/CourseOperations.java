package college.course;
import static java.lang.System.out;
public class CourseOperations{
	public String[] courses;
	
	public  void createCourses(int numOfCourses){
		courses=new String[numOfCourses];
	}
	
	public String[] getCourses(){
		return courses;
	}
	public void displayCourses(){
		for(String course : courses) {
				out.println("course : "+course);
		}
	}
	public void addCourses(String courseName ,int indexNum){
		courses[indexNum]=courseName;
	}	
	
	public boolean searchCourse(String courseName) {
		boolean isFound=false;
		
		for(String course : courses) {
			if(course.equals(courseName)){
				isFound=true;
				break;
			}
		}
		return isFound;
				
	}	
	public boolean removeCourse(String courseName) {
		boolean isRemoved=false;
		
		for(int indexNum=0;indexNum<courses.length;indexNum++)  {
			if(courses[indexNum].equals(courseName)){
				isRemoved=true;
				break;
			}
		}
		return isRemoved;
	}
	
	public boolean replaceCourse(String oldCourseName , String newCourseName) {
	boolean isReplaced=false;
		
		for(int indexNum=0;indexNum<courses.length;indexNum++)  {
			if(courses[indexNum].equals(oldCourseName)){
				courses[indexNum]=newCourseName;
				isReplaced=true;
				break;
			}
		}
		return isReplaced;
	}
	
	
	
	
	
	/*public String[] courses={"BCA","MCA","BTECH","MTECH","BSC","MSC","BCA"};
	
	public void displayCourses(){
		//Using For Each Loop , Morden 
		for(String course : courses) {
				out.println("course : "+course);
		}*/
		
		//Usinf For Loop
		/*for(int indexNum=0;indexNum<course.length;indexNum++) {
			
		String course1=course[indexNum];

		out.println("course : "+course1);

		}*/
		//Index based access , Index by index access
		/*String course1=course[0];
		String course2=course[1];
		String course3=course[2];
		String course4=course[3];
		String course5=course[4];
		String course6=course[5];
		String course7=course[6];
		out.println("course1 : "+course1);
		out.println("course2 : "+course2);
		out.println("course3 : "+course3);
		out.println("course4 : "+course4);
		out.println("course5 : "+course5);
		out.println("course6 : "+course6);
		out.println("course7 : "+course7);*/
	//}

}	