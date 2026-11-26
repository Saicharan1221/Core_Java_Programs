package com.codegnan.app.javaapp27.mathematics.shape.threed;

import com.codegnan.app.javaapp27.mathematics.shape.ShapeBorder;
import com.codegnan.app.javaapp27.mathematics.shape.ShapeColor;
import com.codegnan.app.javaapp27.mathematics.shape.ThreeDimensionalShape;

public class Cube extends ThreeDimensionalShape implements ShapeColor, ShapeBorder {
    public Cube(String shapeName, double side) {
        super(shapeName, side);
    }

    @Override
    public double calculateSurfaceArea() {
        double surfaceArea = 6.0 * getSide() * getSide();

        return surfaceArea;
    }

    @Override
    public double calculateVolume() {
        double volume = getSide() * getSide() * getSide();

        return volume;
    }

    @Override
    public String fillColor(String colorName) {
        return colorName;
    }

    @Override
    public int createBorder(int thickness) {
        return thickness;
    }
}