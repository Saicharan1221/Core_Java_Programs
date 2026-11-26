package com.codegnan.app.javaapp28.program;
import com.codegnan.app.javaapp28.entity.Customer;
import com.codegnan.app.javaapp28.entity.Product;

import static java.lang.System.out;

public class MainProgram1 {
    public static void main(String[] args){
        Customer customer=new Customer(101,"Maggi",'M');
        Customer customer2=new Customer(101,"Maggi",'M');
        out.println(customer.toString());
        out.println(customer.equals(customer2));
      /*  Product product=new Product(101,"Maggi",25.0);
        Product product2=new Product(101,"Maggi",25.0);
        boolean result = product.equals(product2);
        out.println(result);
        String res=product.toString();
        out.println(product.toString());

        Customer customer=new Customer(101,"Maggi",'male');
        //Customer customer2=new Customer(102,"yeppi", "female");
      //  boolean result1 = customer.equals(customer2);
       // out.println(result1);
       String res1=customer.toString();
        out.println(res1);*/
    }
}

