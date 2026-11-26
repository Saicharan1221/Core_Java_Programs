package com.codegnan.app.javaapp39.program;

import com.codegnan.app.javaapp39.entity.Product;
import com.codegnan.app.javaapp39.service.ProductService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

import static java.lang.System.out;

public class MainProgram1 {
    public static  void main(String[] args){
        var productService=new ProductService();

        //  THIS ARE OF ARRAYLIST  COLLECTIONS
        //ArrayList<Product> listOfProducts=productService.getProductList();   getProducts
       /* ArrayList<Product> listOfProducts=productService.findProductByCategory("Laptop");
        ArrayList<Product> listOfProducts=productService.findProductByCategory("Electronics");      CALLING THE FINDPRODUCTCATEGORY METHOD
        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/
        // CALLING THE FINDPRODUCTBYSUBCATEGORY METHOD.
        /*ArrayList<Product> listOfProducts=productService.findProductBySubCategory("Electronics","Audio");
        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/



        // THIS  ARE LINKEDLIST COLLECTION
        /* LinkedList<Product> listOfProducts=productService.findProductBySubCategory("Electronics","Audio");
        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/

        // THIS ARE  VECTOR COLLECTION

        Vector<Product> listOfProducts=productService.getProductList();
        for (Product product : listOfProducts) {

            out.println(product);
        }
            out.println();
        listOfProducts=productService.findProductBySubCategory("Electronics","Audio");

        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }

    }

}
