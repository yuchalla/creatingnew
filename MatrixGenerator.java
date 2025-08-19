import java.util.Random;

public class MatrixGenerator {
    public static void generateMatrix(int n) {
        // Input validation
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }

        // Create Random object for generating 0s and 1s
        Random random = new Random();

        // Generate and print the matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Generate random 0 or 1
                int value = random.nextInt(2);
                System.out.print(value + " ");
            }
            // New line after each row
            System.out.println();
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        System.out.println("Example with n = 10:");
        generateMatrix(10);
    }
}