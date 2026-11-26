package com.codegnan.app.javaapp26.program;

class Square {

    public void display(){
        System.out.println("Program of Square");
    }
}
class Calualate extends Square {
    public void display(){
        System.out.println("Program of calcualate");
    }
    public int findArea(int side){
        int result=side*side;
        return result;
    }
}

public class MainProgram {
    public static void main(String[] args) {
        System.out.println("Hello World");
        Calualate calualate = new Calualate();
        calualate.display();
        int result=calualate.findArea(4);
        System.out.println(result);

    }
}
