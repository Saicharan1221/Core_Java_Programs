package com.codegnan.app.javaapp30.entity;
public record Customer(int id, String name, char gender) {
}

/*public class Customer {
    public int id;
    public String name;
    public char gender;

    public Customer() {

    }
    public Customer(int id, String name, char gender){
        this.id=id;
        this.name=name;
        this.gender=gender;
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
    public void setGender(char gender) {
        this.gender=gender;
    }
    public char getGender(){
        return gender;
    }


    @Override
    public String toString() {
        String objectInfo ="Customer [";
        objectInfo += ", id()  = "+id;
        objectInfo += ", name()  = "+name;
        objectInfo += ", gender()  = "+gender;
        objectInfo += "]";


        return objectInfo;
    }

    @Override
    public boolean equals(Object obj) {
        boolean areEqual = false;

        // RETRIEVE THE CURRENT OBJET(TO BE COMPARED)
        // AND THE ANOTHER OBJECT(TO BE COMPARED WITH)
        Customer currentObject = this;
        Customer anotherObject = (Customer) obj;//DOWNCASTING

        // RETRIEVE THE DATA FROM BOTH OBJECTS
        int proId = currentObject.getId();
        String proName=currentObject.getName();
        char proGender = currentObject.getGender();

        int proId2 = anotherObject.getId();
        String proName2=anotherObject.getName();
        char proGender2 = anotherObject.getGender();



        // COMPARISON LOGIC
        if ( proId==proId2 && proName.equals(proName2)
                && proGender == proGender2) {
            areEqual = true;
        }

        return areEqual;
    }
}*/
