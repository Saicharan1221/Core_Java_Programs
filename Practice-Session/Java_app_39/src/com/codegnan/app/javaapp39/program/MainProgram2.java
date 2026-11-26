package com.codegnan.app.javaapp39.program;

import com.codegnan.app.javaapp39.entity.Product;
import com.codegnan.app.javaapp39.service.ProductService2;

import java.time.LocalDate;
import java.util.*;

import static java.lang.System.out;

public class MainProgram2 {
    public static  void main(String[] args){
        var productService2=new ProductService2();

        TreeSet<Product> listOfProducts=productService2.getProductList2();
        for (Product product : listOfProducts) {

            out.println(product);
        }
        out.println();

        listOfProducts=productService2.findProductBySubCategory("Electronics","Audio");

        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }


        //lINKEDHASHSET IN  THE SECOND  COLLECTION FRAME UNDER THE SET COLLECTION
        /*LinkedHashSet<Product> listOfProducts=productService2.getProductList2();
        for (Product product : listOfProducts) {

            out.println(product);
        }
        out.println();

        listOfProducts=productService2.findProductBySubCategory("Electronics","Audio");

        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/



        // HASH SET METHOD CALLING
       /* HashSet<Product> listOfProducts=productService2.getProductList2();
        for (Product product : listOfProducts) {

            out.println(product);
        }
        out.println();
        listOfProducts=productService2.findProductBySubCategory("Electronics","Audio");

        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/


   }

}
