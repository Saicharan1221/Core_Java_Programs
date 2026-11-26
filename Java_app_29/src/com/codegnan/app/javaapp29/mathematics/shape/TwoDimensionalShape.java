package com.codegnan.app.javaapp29.mathematics.shape;

public abstract class TwoDimensionalShape extends BasicShapes {
    private double sideLength;
    private double sideWidth;

    public TwoDimensionalShape(String shapeName, double sideLength) {
        super(shapeName);

        this.sideLength = sideLength;
    }

    public TwoDimensionalShape(String shapeName, double sideLength, double sideWidth) {
        super(shapeName);

        this.sideLength = sideLength;
        this.sideWidth = sideWidth;
    }

    public double getSideLength() {
        return sideLength;
    }

    public void setSideLength(double sLength) {
        sideLength = sLength;
    }

    public double getSideWidth() {
        return sideWidth;
    }

    public void setSideWidth(double sWidth) {
        sideWidth = sWidth;
    }

    public abstract double calculateArea();

    public abstract double calculatePerimeter();
}