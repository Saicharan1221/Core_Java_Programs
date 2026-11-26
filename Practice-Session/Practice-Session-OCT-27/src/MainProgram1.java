import static java.lang.System.out;

class Product  {
    public int id;
    public String name;
    public double price;

    public Product (){

    }
    public Product (int proId,String proName , double proPrice){
        this.id=proId;
        this.name=proName;
        this.price=proPrice;

    }


    public  void setProductId(int id){
        this.id=id;
    }
    public int getProductId(){
        return id;
    }
    public  void setProductName(String name){
        this.name=name;
    }
    public String getProductName(){
        return name;
    }
    public  void setProductPrice(double price){
        this.price=price;
    }
    public double getProductPrice(){
        return price;
    }

}

class ElectronicProduct  extends  Product {
    public int warrantyYears;

    public ElectronicProduct() {

    }

    public ElectronicProduct(int id, String name , double price, int warrantyYears ){
        super(id,name, price);
        this.warrantyYears=warrantyYears;
    }

    public  void setWarrantyYears(int warrantyYears){
        this.warrantyYears=warrantyYears;

    }
    public int getWarrantyYears(){
        return warrantyYears;
    }




}




public class MainProgram1{
    public static void main(String[] args) {
        //Student student=new Student(101,"Saicharan",100.00);
        ElectronicProduct electronicProduct = new ElectronicProduct(101,"Laptop",75000.00,3);
        int productIdId=electronicProduct.getProductId();
        out.println("Product id : "+productIdId);


        String productName=electronicProduct.getProductName();
        out.println("Product Name : "+productName);
        double productPrice=electronicProduct.getProductPrice();
        out.println("Product Price : "+productPrice);
        int productWarenty=electronicProduct.getWarrantyYears();
        out.println("Product warrenty Years : "+productWarenty);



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