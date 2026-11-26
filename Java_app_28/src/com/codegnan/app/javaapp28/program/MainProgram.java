package com.codegnan.app.javaapp28.program;
import com.codegnan.app.javaapp28.mathematics.shape.twod.Rectangle;
import com.codegnan.app.javaapp28.mathematics.shape.twod.Square;

import static java.lang.System.out;

public class MainProgram {
    public static void main(String[] args) {
        Square shape1 = new Square("SQUARE 1", 6);
        Square shape2 = new Square("SQUARE 2", 4);
        //Square shape2 = new Square("SQUARE 1", 6);

        boolean areSame = shape1.equals(shape2);
        out.println(areSame);

        /*Square shape1 = new Square("SQUARE 1", 6);
        Square shape2 = new Square("SQUARE 2", 4);
        Rectangle shape3 = new Rectangle("RECTANGLE 1", 2, 4);
        Rectangle shape4 = new Rectangle("RECTANGLE 2", 3, 6);

        out.println(shape1);
        out.println(shape2);
        out.println(shape3);
        out.println(shape4);*/

        /*String s1 = shape1.toString();
        out.println(s1);
        String s2 = shape2.toString();
        out.println(s2);
        String s3 = shape3.toString();
        out.println(s3);
        String s4 = shape4.toString();
        out.println(s4);*/

        /*double shape1Area = shape1.calculateArea();
        double shape1Perimeter = shape1.calculatePerimeter();
        String shape1Name = shape1.getShapeName();
        out.println("Area of " + shape1Name + " is " + shape1Area);
        out.println("Perimeter of " + shape1Name + " is " + shape1Perimeter);

        double shape2Area = shape2.calculateArea();
        double shape2Perimeter = shape2.calculatePerimeter();
        String shape2Name = shape2.getShapeName();
        out.println("Area of " + shape2Name + " is " + shape2Area);
        out.println("Perimeter of " + shape2Name + " is " + shape2Perimeter);*/
    }

}
