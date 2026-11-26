package com.codegnan.app.hosipatalManagementsystem.parentClass;

import static java.lang.System.out;

public abstract  class Person {
    public int personId;
    public String personName;
    public long contactNumber;

    public Person(){

    }

    public Person(int perId,String perName,long perContact) {
        this.personId = perId;
        this.personName = perName;
        this.contactNumber = perContact;
    }

    public void displayDetails() {
        out.println("Person Name :"+personName);
        out.println("Person Id :"+personId);
        out.println("Person Contact Number : "+contactNumber);
    }

    public String displayRole(String role) {
        return  role;
    }



}
