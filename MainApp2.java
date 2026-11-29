/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shapeapp;

/**
 *
 * @author STSambo
 */
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class to test Circle and Cylinder
 */
public class MainApp2 {
/**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Collection (ArrayList with generics)
        ArrayList<Circle> shapes = new ArrayList<>();

        while (true) {

            try {

                // Ask user input
                System.out.print("Enter shape (CIRCLE:r or CYLINDER:r,h) or 'exit': ");
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                // String manipulation
                input = input.toUpperCase().trim();

                String[] parts = input.split(":");

                String type = parts[0];

                if (type.equals("CIRCLE")) {

                    String radius = parts[1];

                    // Create Circle object
                    Circle c = new Circle(radius);
                    shapes.add(c);

                } else if (type.equals("CYLINDER")) {

                    String[] values = parts[1].split(",");

                    String radius = values[0].trim();
                    String height = values[1].trim();

                    // Create Cylinder object
                    Cylinder cy = new Cylinder(radius, height);
                    shapes.add(cy);

                } else {
                    System.out.println("Invalid format! Use CIRCLE:radius or CYLINDER:radius,height");
                }

            } catch (InvalidDimensionException e) {

                // Custom exception handling
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                // Other errors
                System.out.println("Invalid input format, Use CIRCLE:radius or CYLINDER:radius,height.");

            } finally {

                // Always executes
                System.out.println("Processing complete.");
            }
        }

        // Display all objects (polymorphism)
        System.out.println("\nStored Shapes:");

        for (Circle shape : shapes) {
            System.out.println(shape.toString());
        }

        scanner.close();
    }
}
