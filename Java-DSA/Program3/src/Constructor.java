import static java.lang.System.out;

public class Constructor {

    public Constructor(){
        out.println("Constructor Without Parameter OR  Default Constructor");
    }
    public Constructor(int employyeId){
        out.println("Employee ID :"+employyeId);
    }
    public Constructor(String name , int age, Double salary){
        out.println("Employee Name :"+name);
        out.println("Employee age :"+age);
        out.println("Employee salary :"+salary);
    }
    public static void main(String[] args){
      Constructor constructor = new Constructor();
      Constructor constructor1= new Constructor(101);
      Constructor constructor2=new Constructor("saiCharan",20,500000.0);


    }


}
