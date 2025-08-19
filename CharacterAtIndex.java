import java.util.Scanner;

public class CharacterAtIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get string from user
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();
        
        System.out.println("Original String = " + str);
        System.out.println("String length is: " + str.length());
        
        // Get position from user
        while (true) {
            System.out.print("\nEnter a position (or -1 to exit): ");
            
            try {
                int position = scanner.nextInt();
                
                // Check if user wants to exit
                if (position == -1) {
                    System.out.println("Program ended.");
                    break;
                }
                
                // Get and display character at the position
                System.out.println("The character at position " + position + " is " + str.charAt(position));
                
            } catch (StringIndexOutOfBoundsException e) {
                System.out.println("Error: Position must be between 0 and " + (str.length() - 1));
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number");
                scanner.nextLine(); // Clear invalid input
            }
        }
        
        scanner.close();
    }
}