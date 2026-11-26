package com.codegnan.app.javaapp29.mathematics.shape.twod;

import com.codegnan.app.javaapp29.mathematics.shape.TwoDimensionalShape;

public class Rectangle extends TwoDimensionalShape {
    public Rectangle(String shapeName, double sideLength, double sideWidth) {
        super(shapeName, sideLength, sideWidth);
    }

    @Override
    public double calculateArea() {
        double area = getSideLength() * getSideWidth();

        return area;
    }

    @Override
    public double calculatePerimeter() {
        double perimeter = 2 * (getSideLength() + getSideWidth());

        return perimeter;
    }
    @Override
    public String toString() {
        String objectInfo = "";

        objectInfo += "Rectangle[";
        objectInfo += "shapeName=" + getShapeName();
        objectInfo += ",sideLength=" + getSideLength();
        objectInfo += ",sideWidth=" + getSideWidth();
        objectInfo += ", calculateArea()=" + calculateArea();
        objectInfo += ", calculatePerimeter()=" + calculatePerimeter();
        objectInfo += "]";

        return objectInfo;
    }

}