/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shapeapp;

/**
 *
 * @author STSambo
 */
/**
 * Circle class
 * Demonstrates encapsulation and string-to-double conversion
 */

public class Circle {

    // Private variable (encapsulation)
    private double radius;

    // Constructor with String input
    public Circle(String radius) throws Exception {

        try {
            this.radius = Double.parseDouble(radius);

            // Check for negative value
            if (this.radius < 0) {
                throw new InvalidDimensionException("Radius cannot be negative.");
            }

        } catch (NumberFormatException e) {
            throw new InvalidDimensionException("Invalid radius value.");
        }
    }

    // Method to calculate area of circle
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Getter
    public double getRadius() {
        return radius;
    }

    // Override toString()
    @Override
    public String toString() {
        return "Circle: radius = " + radius + ", area = " + calculateArea();
    }
}
    