package com.codegnan.app.javaapp29.entity;

public class  Product {
    public int id;
    public String name;
    public double price;

    public Product() {

    }
    public Product(int id, String name, double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }

    public void setId(int id) {
        this.id=id;
    }
    public int getId() {
        return id;
    }
    public void setName(String name) {
        this.name=name;
    }
    public String getName() {
        return name;
    }
    public void setPricee(double price) {
        this.price=price;
    }
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        String objectInfo ="Product [";
        objectInfo += ", id()  = "+id;
        objectInfo += ", name()  = "+name;
        objectInfo += ", price()  = "+price;
        objectInfo += "]";


        return objectInfo;
    }

    @Override
    public boolean equals(Object obj) {
        boolean areEqual = false;

        // RETRIEVE THE CURRENT OBJET(TO BE COMPARED)
        // AND THE ANOTHER OBJECT(TO BE COMPARED WITH)
        Product currentObject = this;
        Product anotherObject = (Product) obj;//DOWNCASTING

        // RETRIEVE THE DATA FROM BOTH OBJECTS
        int proId = currentObject.getId();
        String proName=currentObject.getName();
        double proPrice = currentObject.getPrice();

        int proId2 = anotherObject.getId();
        String proName2=anotherObject.getName();
        double proPrice2 = anotherObject.getPrice();



        // COMPARISON LOGIC
        if ( proId==proId2 && proName.equals(proName2)
                && proPrice == proPrice2) {
            areEqual = true;
        }

        return areEqual;
    }
}
