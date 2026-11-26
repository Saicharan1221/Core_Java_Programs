package com.codegnan.app.javaapp40.program;

import com.codegnan.app.javaapp40.entity.Product;
import com.codegnan.app.javaapp40.service.ProductService;

import java.time.LocalDate;
import java.util.*;
import static java.lang.System.out;
import java.util.Iterator;
public class MainProgram1 {
    public static  void main(String[] args){
        var productService=new ProductService();
        List<Product> listOfProducts=productService.getProductList();

        Map<String,Double> productsMap=productService.getProductsWithNameAndPrice(); // Using  the  LinkedHashMap to  reterview specific  key value pairs is using the HASHMAP
        out.println(productsMap);

        /*Map<String,Double> productsMap=productService.getProductsWithNameAndPrice(); // Using  the  HashMap to  reterview specific  key value pairs is using the HASHMAP
        out.println(productsMap);*/









        // Iterator<Product> iterator=listOfProducts.listIterator();  // Entire iteration of List
        //Iterator<Product> iterator=listOfProducts.listIterator(24);//  index based listItertion method  from Iteration Iterface

        //
        ListIterator<Product> iterator=listOfProducts.listIterator();
        while(iterator.hasNext()){
            Product product = iterator.next();
            //out.println(product);
        }
        while(iterator.hasPrevious()){  // BackWard  Direction OR  we can print the Map in Reverse using Predefind method like hasPrevious()
            Product product = iterator.previous();
            out.println(product);
        }



        /*int indexPos=listOfProducts.size();  // Predefined Method Size()
        int index=indexPos/2;
        Iterator<Product> iterator=listOfProducts.listIterator(index-1);
        while(iterator.hasNext()){
            Product product = iterator.next();
            out.println(product);
        }*/



        // Updated by iterator method from Iteration interface
       /* List<Product> listOfProducts=productService.getProductList();
        out.println(listOfProducts);
        boolean isProductUPdated = productService.updateProduct(1,79.9);
        if(isProductUPdated){
            out.println("Successfully Product Updated");
        }else{
            out.println("Product not Updated ");
        }

        out.println();
        out.println("======AFTER Updated=======");
        out.println(listOfProducts);*/


        // Iterator  using for time of iteration   deleted Product
       /* boolean isProductDeleted = productService.deleteProduct(1);
        if(isProductDeleted){
            out.println("Successfully Deleted Product");
        }else{
            out.println("Product not deleted ");
        }*/
        /*Iterator<Product> iterator=listOfProducts.iterator();
        while(iterator.hasNext()){
            Product product = iterator.next();
            out.println(product);
        }*/

        /*out.println();
        out.println("======AFTER DELETED=======");


            out.println(listOfProducts);*/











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

      /*  List<Product> listOfProducts=productService.getProductList();
        for (Product product : listOfProducts) {

            out.println(product);
        }*/
           /* out.println();
        listOfProducts=productService.findProductBySubCategory("Electronics","Audio");

        if(listOfProducts.isEmpty()){
            out.print("There is no items in this  catogery type ");
        }else {
            for (Product product : listOfProducts) {
                out.println(product);
            }
        }*/

    }

}
