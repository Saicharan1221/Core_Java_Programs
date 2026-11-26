import static java.lang.System.out;

class Student {
    public int studentId;
    public String name;
    public double marks;

    public Student(){

    }
    public Student(int id,String stuName , double stuMarks){
        this.studentId=id;
        this.name=stuName;
        this.marks=stuMarks;

    }


    public  void setStudentId(int studentId){
        this.studentId=studentId;
    }
    public int getStudentId(){
        return studentId;
    }
    public  void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public  void setMarks(double marks){
        this.marks=marks;
    }
    public double getMarks(){
        return marks;
    }

}

class CollegeStudent extends  Student {
    public String course;
    public String collegeName;
    public CollegeStudent() {

    }

    public CollegeStudent(int id, String name , double marks, String course, String collegeName){
        super(id,name, marks);
        this.collegeName=collegeName;
        this.course=course;
    }

    public  void setCourse(String stuCourse){
        this.course=stuCourse;

    }
    public String getCourse(){
        return course;
    }

    public  void setCollegeName(String stuCollegeName){
        this.collegeName=stuCollegeName;

    }
    public String getCollegeName(){
        return collegeName;
    }


}




public class Main{
    public static void main(String[] args) {
        //Student student=new Student(101,"Saicharan",100.00);
        CollegeStudent collegeStudent = new CollegeStudent(101,"Saicharan",100.00,"B-Tech","Codegnan");
        int studentId=collegeStudent.getStudentId();
        out.println("Student id : "+studentId);
        String studentName=collegeStudent.getName();
        out.println("Student Name : "+studentName);
        double studentMarks=collegeStudent.getMarks();
        out.println("Student Marks : "+studentMarks);
        String studentCourse=collegeStudent.getCourse();
        out.println("Student Course : "+studentCourse);
        String studentCollege=collegeStudent.getCollegeName();
        out.println("Student College Name  : "+studentCollege);




        //int studentId=student.setStudentId();
        //out.println("Student id : "+studentId);
      //collegeStudent.setStudentId(101);
        /*int studentId=collegeStudent.getStudentId();
        out.println("Student id : "+studentId);
        /*collegeStudent.setName("SaiCharan");
        String studentName=collegeStudent.getName();
        out.println("Student Name : "+studentName);
        collegeStudent.setMarks(100.00);
        double studentMarks=collegeStudent.getMarks();
        out.println("Student Marks : "+studentMarks);


        collegeStudent.setCourse("B-Tech- CSE ");
        String studentCourse=collegeStudent.getCourse();
        out.println("Student Course : "+studentCourse);

        collegeStudent.setCollegeName("Codegnan");
        String studentCollege=collegeStudent.getCollegeName();
        out.println("Student College Name  : "+studentCollege);*/




    }
}