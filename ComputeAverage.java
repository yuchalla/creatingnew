import java.util.Scanner;

public class ComputeAverage {
    public static double calculateAverage(int num1, int num2, int num3) {
        return (num1 + num2 + num3) / 3.0;  // Using 3.0 to ensure floating-point division
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get input from user
        System.out.print("Input the first number: ");
        int first = scanner.nextInt();
        
        System.out.print("Input the second number: ");
        int second = scanner.nextInt();
        
        System.out.print("Input the third number: ");
        int third = scanner.nextInt();
        
        // Calculate average
        double average = calculateAverage(first, second, third);
        
        // Print result
        System.out.printf("The average of %d, %d, and %d is: %.2f", 
                          first, second, third, average);
        
        scanner.close();
    }
}