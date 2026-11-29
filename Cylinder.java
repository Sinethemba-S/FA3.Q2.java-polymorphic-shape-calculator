/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shapeapp;

/**
 *
 * @author STSambo
 */
/**
 * Cylinder class that extends Circle
 */
public class Cylinder extends Circle {

    private double height;

    // Constructor
    public Cylinder(String radius, String height) throws Exception {
        super(radius); // call parent constructor

        try {
            this.height = Double.parseDouble(height);

            if (this.height < 0) {
                throw new InvalidDimensionException("Height cannot be negative.");
            }

        } catch (NumberFormatException e) {
            throw new InvalidDimensionException("Invalid height value.");
        }
    }

    // Override calculateArea()
    @Override
    public double calculateArea() {

        double radius = getRadius();

        // Surface area of cylinder
        return 2 * Math.PI * radius * (radius + height);
    }

    // Override toString()
    @Override
    public String toString() {
        return "Cylinder: radius = " + getRadius()
                + ", height = " + height
                + ", surface area = " + calculateArea();
    }
}

