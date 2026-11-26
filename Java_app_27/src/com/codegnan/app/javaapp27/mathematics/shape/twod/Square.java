package com.codegnan.app.javaapp27.mathematics.shape.twod;
import com.codegnan.app.javaapp27.mathematics.shape.ShapeColor;
import com.codegnan.app.javaapp27.mathematics.shape.TwoDimensionalShape;

import java.awt.*;
public class Square extends TwoDimensionalShape implements ShapeColor {
    public Square(String shapeName, double sideLength) {
        super(shapeName, sideLength);
    }

    @Override
    public double calculateArea() {
        double area = getSideLength() * getSideLength();

        return area;
    }

    @Override
    public double calculatePerimeter() {
        double perimeter = 4 * getSideLength();

        return perimeter;
    }

    @Override
    public String fillColor(String colorName) {
        return colorName;
    }

    @Override
    public String toString() {
        String objectInfo = "";

        objectInfo += "Square[";
        objectInfo += "shapeName=" + getShapeName();
        objectInfo += ",sideLength=" + getSideLength();
        objectInfo += ", calculateArea()=" + calculateArea();
        objectInfo += ", calculatePerimeter()=" + calculatePerimeter();
        objectInfo += "]";

        return objectInfo;
    }

    @Override
    public boolean equals(Object object) {
        boolean areEqual = false;

        // RETRIEVE THE CURRENT OBJET(TO BE COMPARED)
        // AND THE ANOTHER OBJECT(TO BE COMPARED WITH)
        Square currentObject = this;
        Square anotherObject = (Square) object;//DOWNCASTING

        // RETRIEVE THE DATA FROM BOTH OBJECTS
        String shapeName1 = currentObject.getShapeName();
        double shape1SideLength = currentObject.getSideLength();

        String shapeName2 = anotherObject.getShapeName();
        double shape2SideLength = anotherObject.getSideLength();

        // COMPARISON LOGIC
        if (shapeName1.equals(shapeName2)
                && shape1SideLength == shape2SideLength) {
            areEqual = true;
        }

        return areEqual;
    }
}
