package student.operations;
import student.operations.StudentMarks;
import java.util.Scanner;
import static java.lang.System.out;
public class MainProgram{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		
		StudentMarks studentMarks = new StudentMarks();
		int choice;
		
		out.println("STUDENT MARKS REGISTER ");
		out.print("""
		Enter 1, for addMarks,
		Enter 2, for displayMarks,
		Enter 3, for updateMark,
		Enter 4, for DisplaySummary,
		Enter 5,for Exit;
		""");
		out.println();
		out.println("Enter Your Choice : ");
		choice=sc.nextInt();
		
		while(choice!=5) {
			
		if(choice==1) {
			for(int i=0;i<studentMarks.marks.length;i++) {
					out.print("Enter marks: ");
							int mark = sc.nextInt();

							int studentNumber = studentMarks.addMark(mark);

							if (studentNumber != -1) {
								out.println("Marks added for Student " + studentNumber + ".");
							}
			}
		} else if(choice==2) {
			studentMarks.displayMarks();
		}else if(choice==3) {
			out.print("enter the student number : ");
			int student=sc.nextInt();
			out.print("enter the Marks : ");
			int mark=sc.nextInt();
			
			int update=studentMarks.updateMark(student,mark);
			
			if(update!=-1){
				out.println("Marks added for Student " + student + ".");
			}
			
		}else if(choice==4) {
			if(studentMarks.getStudentCount()  == 0) {
				out.println("No Student recorded Found Yet.");
			} else {
				int count=studentMarks.getStudentCount() ;
				int totalMarks=studentMarks.calculateTotal();
				double average=studentMarks.calculateAverage();
				int highestMarks=studentMarks.findHighestMark();
				
				out.println("Count of Student :"+count);
				out.println("Total Marks of Student : "+totalMarks);
				out.println("Average Marks of Student : %.2f%n "+average);
				out.println("Highest Marks of Student : "+highestMarks);
			}
		}
		 out.println("Enter Your Choice : ");
            choice = sc.nextInt();	
	}
		out.println("! THANK YOU");
	}
}	











