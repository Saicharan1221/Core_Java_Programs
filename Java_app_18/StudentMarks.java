package student.operations;
import static java.lang.System.out;
import java.util.*;
public class StudentMarks {
		public int[] marks=new int[5];
		int count=0;
		int total=0;
		public int addMark(int mark) {
			if (count >= marks.length) {
            out.println("Register is full. Maximum 5 students allowed.");
            return -1;
        }

        if (mark < 0 || mark > 100) {
           out.println("Invalid marks. Enter a value from 0 to 100.");
            return -1;
        }

        marks[count] = mark;
        count++;

        return count;
    }
		public void displayMarks(){
			 if (count == 0) {
            out.println("No marks recorded yet.");
            return;
        }
			for(int mark : marks){
				int student=0;
				out.println("Student : "+ (student++));
				out.println("Marks : "+mark);
			}
		}
		
		public int updateMark(int studentNumber, int newMark) {
			if (studentNumber < 1 || studentNumber > count) {
            out.println("Invalid student number.");
            return -1;
        }

        if (newMark < 0 || newMark > 100) {
            out.println("Invalid marks. Enter a value from 0 to 100.");
            return -1;
        }

        marks[studentNumber - 1] = newMark;

        return newMark;
		}
		
		public int getStudentCount() {
			return count;
		}
		
		public int calculateTotal() {
			for(int i=0;i<marks.length;i++) {
				 total+=marks[i];
			}
			return total;
		}
		
		public double calculateAverage() {
			int result=total/count;
			return result;
		}
		public int findHighestMark() {
			Arrays.sort(marks);
			return marks[marks.length-1];
		
		}	
}




