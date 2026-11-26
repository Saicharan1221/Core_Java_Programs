package com.codegnan.app.javaapp27.mathematics.shape;
import static java.lang.System.out;
public abstract class BasicTwoDShapes extends BasicShapes {
    private double sideLength;
    private double sideWidth;

    public BasicTwoDShapes(String shapeName , double sideLength) {
        super(shapeName);
        this.sideLength=sideLength;
    }
    public BasicTwoDShapes(String shapeName , double sideLength , double sideWidth) {
        super(shapeName);
        this.sideLength=sideLength;
        this.sideWidth=sideWidth;
    }

    public void setSideLength(double sLength) {
        sideLength=sLength;

    }
    public double getSideLength() {
        return sideLength;
    }
    public void setSideWidth(double sWidth) {
        sideWidth=sWidth;

    }
    public double getSideWidth() {
        return sideWidth;
    }

    public abstract double calculateArea();
    public abstract double calculatePerimeter();

}