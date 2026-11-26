package com.codegnan.app.javaAssignment.program;

import com.codegnan.app.javaAssignment.entity.Product;
import com.codegnan.app.javaAssignment.entityOperations.ProductOperations;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args) {
        ProductOperations productOperations = new ProductOperations();
        // Display all initially available products.
        Product[] products = productOperations.getProducts();
        for (Product product : products) {
            out.println(product);
        }

        //3. Add a new product with the following details: o ID: 6 o Name: Webcam o Price: 3200.00
        Product product1=new Product(6,"WebCame",3200.00);
        productOperations.addProducts(product1);


        //4. Add multiple products using the addProducts()
        // method: o ID: 7, Name: Headphones, Price: 1500.00
        // ID: 8, Name: External SSD, Price: 6500.00
        Product product2=new Product(7,"Headphones",1500.00);
        Product product3=new Product(8,"External SSD",6500.00);

       Product[] product={product2,product3};
        productOperations.addMulProducts(product);








    }
}
