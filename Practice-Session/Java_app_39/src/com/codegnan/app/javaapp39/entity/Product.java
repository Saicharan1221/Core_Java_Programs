package com.codegnan.app.javaapp39.entity;

import java.time.LocalDate;

public record Product(int id ,
                      String name ,
                      String catotogery,
                      String subCatogery,
                      double price ) implements Comparable<Product> {

    @Override
    public int compareTo(Product anotherProduct) {
        //Product currentProduct=this;

        return this.name().compareTo(anotherProduct.name());



        /*if(currentProduct.id()> anotherProduct.id()){
            return 1;
        }else if(currentProduct.id()<anotherProduct.id()){
            return -1;
        }else{
            return 0;
        }*/
    }




}
