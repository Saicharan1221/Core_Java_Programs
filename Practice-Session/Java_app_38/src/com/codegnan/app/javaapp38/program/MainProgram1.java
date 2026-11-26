package com.codegnan.app.javaapp38.program;

import com.codegnan.app.javaapp38.entity.Product;
import com.codegnan.app.javaapp38.service.ProductService;

import java.time.LocalDate;
import java.util.ArrayList;

import static java.lang.System.out;

public class MainProgram1 {
    public static  void main(String[] args){
        var productService=new ProductService();

        var product1 = new Product(101,
                "Maggi Atta Noodles",
                25,
                LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-12-03"));
        var product2 = new Product(102,
                "Maggi chips  Noodles",
                25,LocalDate.parse("2026-12-02"),
                LocalDate.parse("2026-12-31"));
        var product3 = new Product(103,
                "orange apple juice",
                25,LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-12-23"));
        var product4 = new Product(104,
                "Maggi vegetable Noodles",
                25,LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-12-13"));
        var product5 = new Product(105,
                "Maggi chicken Noodles",
                25,LocalDate.parse("2026-01-01"),
                LocalDate.parse("2026-12-30"));

        boolean isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product is successful added" : "product1 is not added");
        isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product2 is successful added" : "product2 is not added");
       isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product3 is successful added" : "product3 is not added");
        isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product4 is successful added" : "product4 is not added");
        isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product5 is successful added" : "product5 is not added");

        isProductAdded=productService.addProduct(product1);
        out.print(isProductAdded ? "Product5 is successful added" : "product5 is not added");





        ArrayList <Product> listOfProduct = productService.getProductList();
        out.println();
        for(Object obj:listOfProduct){
            Product product=(Product) obj;
            out.println(product);
        }


        Product product =productService.findProductById(101);

        if(product != null){
            out.println("product  found");

            int productId=product.id();



            out.println("Producrt Id :"+productId);
        }else{
            out.println("product not  found");


        }

        boolean isPriceUpdated= productService.updateProduct(101,200);
        out.println(isPriceUpdated? "Product Price Updated Successfully":"Product Price Not Updated");

        out.println();

        listOfProduct= productService.getProductList();
        for(Object object:listOfProduct){
            Product product0=(Product) object;

            out.println(product0);
        }
        //deleting the product from the list
        boolean isProductDeleted= productService.deleteProduct(101);
        out.println(isProductDeleted? "Product deleted Successfully":"Product not deleted");

        out.println();

        listOfProduct= productService.getProductList();
        for(Object object:listOfProduct){
            Product product0=(Product) object;

            out.println(product0);
        }

       // listOfProduct.add("product6");
      //  out.print()
        listOfProduct= productService.getProductList();
        for(Object object:listOfProduct){
            Product product0=(Product) object;

            out.println(product0);
        }
    }

}
