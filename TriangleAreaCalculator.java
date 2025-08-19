import java.util.Scanner;
import java.util.InputMismatchException;

public class TriangleAreaCalculator {
    public static double calculateArea(double side1, double side2, double side3) {
        if (!isValidTriangle(side1, side2, side3)) {
            throw new IllegalArgumentException("Invalid triangle sides!");
        }
        
        // Calculate semi-perimeter
        double s = (side1 + side2 + side3) / 2;
        
        // Calculate area using Heron's formula
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    public static boolean isValidTriangle(double side1, double side2, double side3) {
        return (side1 + side2 > side3) && 
               (side2 + side3 > side1) && 
               (side1 + side3 > side2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            // Get input from user
            System.out.print("Input Side-1: ");
            double side1 = scanner.nextDouble();
            
            System.out.print("Input Side-2: ");
            double side2 = scanner.nextDouble();
            
            System.out.print("Input Side-3: ");
            double side3 = scanner.nextDouble();
            
            // Calculate and display the area
            double area = calculateArea(side1, side2, side3);
            System.out.printf("The area of the triangle is %.10f%n", area);
            
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");
        } finally {
            scanner.close();
        }
    }
}