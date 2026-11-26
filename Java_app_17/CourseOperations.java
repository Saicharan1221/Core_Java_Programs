package university.operations;

public class CourseOperations {
	public String[] courses={
		"BCA",
		"MCA",
		"BTECH",
		"MTECH",
	};
	
	public String[] bcaCourseEnrollements=new String[5];

	
	public String[] getCourses() {
		return courses;
	}
	public String[] getbcaCourseEnrollements() {
		return bcaCourseEnrollements;
	}
		
	/*public boolean addBcaEnrollment(String studentCode){
		boolean isAdded=false;
		int index=0;
		for(String stuCode : getbcaCourseEnrollements()) {
			if(stuCode==null) {
				bcaCourseEnrollements[index]=studentCode;
				isAdded=true;
				break;
			}
		
		index++;
		}
		
		return isAdded;
	}*/
	
	//public boolean addBcaEnrollments(String[] studentCodes){
		// modern day method are VARARGS - Variable Length Arguments   must be the last parameter or only it must be their
		//public boolean addBcaEnrollments(String str, String... studentCodes){
		public boolean addBcaEnrollments(String... studentCodes){
			
			boolean isAdded=false;
			int index=0;
			for(String stuCode : studentCodes) {
				bcaCourseEnrollements[index]=stuCode;
				index++;
			}
			isAdded=true;
			
			return isAdded;
	}
			


}
