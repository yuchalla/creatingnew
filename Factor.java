import java.util.Scanner;

public class Factor {
    public static String getFactorsOf3(int number) {
        int originalNumber = number;
        number = Math.abs(number);
        
        if (number == 0) {
            return "0 cannot be factored";
        }
        
        StringBuilder result = new StringBuilder();
        result.append(originalNumber).append(" = ");
        
        while (number % 3 == 0) {
            result.append("3 * ");
            number = number / 3;
        }
        
        result.append(number);
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("Input an integer (positive/negative) : ");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        int value = Integer.parseInt(input);
        System.out.println(getFactorsOf3(value));  // Added println here
    
        scanner.close();
    }
}