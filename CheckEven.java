import java.util.Scanner;

public class CheckEven {
    public static boolean hasAllEvenDigits(int number) {
        // Handle negative numbers by converting to positive
        number = Math.abs(number);
        
        // Handle zero case
        if (number == 0) {
            return true;  // 0 is considered even
        }
        
        // Check each digit
        while (number > 0) {
            int digit = number % 10;
            if (digit % 2 != 0) {
                return false;  // Found an odd digit
            }
            number /= 10;
        }
        
        return true;  // All digits were even
    }

    // Main method for testing
    public static void main(String[] args) {
        java.util.Scanner scanner = new Scanner(System.in);
        System.out.println("Input an Integer:");
        int test=scanner.nextInt();
        boolean result = hasAllEvenDigits(test);
        System.out.println("Input an integer: " + test);
        System.out.println("Check whether every digit of the said integer is even or not!");
        System.out.println(result);
        scanner.close();
    }
}