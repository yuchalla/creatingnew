import java.util.Scanner;

public class EndsWith {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get main string
        System.out.print("Enter the main string: ");
        String mainStr = scanner.nextLine();
        
        // Get ending to check
        System.out.print("Enter the ending to check: ");
        String ending = scanner.nextLine();
        
        // Check using endsWith() method
        boolean result = mainStr.endsWith(ending);
        
        // Display result
        System.out.println("\n\"" + mainStr + "\" ends with \"" + ending + "\"? " + result);

        
        scanner.close();
    }
}