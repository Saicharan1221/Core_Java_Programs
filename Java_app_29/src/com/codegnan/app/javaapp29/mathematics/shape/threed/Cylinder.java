package com.codegnan.app.javaapp29.mathematics.shape.threed;

import com.codegnan.app.javaapp29.mathematics.shape.ThreeDimensionalShape;

public class Cylinder extends ThreeDimensionalShape {
    public Cylinder(String shapeName, double height, double radius) {
        super(shapeName, height, radius);
    }

    @Override
    public double calculateSurfaceArea() {
        double surfaceArea = 2.0 * pi * getRadius() * (getRadius() + getHeight());

        return surfaceArea;
    }

    @Override
    public double calculateVolume() {
        double volume = pi * getRadius() * getHeight();

        return volume;
    }
}