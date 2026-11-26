import static java.lang.System.out;

 public class Restaurent {
    public void displayResturantDetails(){
        out.println("===============================================");
        out.println("Resturent  Name : Srikanth Biryani Resturent  ");
        out.println("Sddress : Hyderabad H");
        out.println("All Friends and Family can Enjoy ");
        out.println("================================================");
    }
    public  double foodBill(double quantity ,double price){

        out.println();
        out.println("Listedd items quamtity and With Price ");
        out.println("================================================");
        out.println();
        out.println("Biryani quamtity :"+quantity+" = "+price);

        return quantity*price;
    }
    public double calculateGstBill(double gst,double price){
        return (price/100)*gst;
    }



    public static void main(String[] args){
        Restaurent restaurent = new Restaurent();
        restaurent.displayResturantDetails();
       double price = restaurent.foodBill(1.0,500.0);
       out.println("price is :"+price);
       double gst = restaurent.calculateGstBill(5.0,500);
       out.println("Gst on Price : "+gst);
        out.println();
       out.println("==============================================");
       out.println("Final Bill :"+(gst+price));
        out.println("==============================================");


    }

}
