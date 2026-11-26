package com.codegnan.app.javaapp27.mathematics.shape;

public abstract  class ThreeDimensionalShape extends BasicShapes{
    public final double pi = 3.141592653589793;
    private double side;
    private double height;
    private double radius;

    public ThreeDimensionalShape(String shapeName, double side) {
        super(shapeName);

        this.side = side;
    }

    public ThreeDimensionalShape(String shapeName, double height, double radius) {
        super(shapeName);

        this.height = height;
        this.radius = radius;
    }

    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public abstract double calculateSurfaceArea();
    public abstract double calculateVolume();
}
