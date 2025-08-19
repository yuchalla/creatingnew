import java.util.Scanner;

public class Stringcompare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get first string
        System.out.print("Enter string 1: ");
        String str1 = scanner.nextLine();
        
        // Get second string
        System.out.print("Enter string 2: ");
        String str2 = scanner.nextLine();
        
        // Display the strings
        System.out.println("\nString 1: " + str1);
        System.out.println("String 2: " + str2);
        
        // Compare strings ignoring case
        int result = str1.compareToIgnoreCase(str2);
        
        // Display result
        if (result == 0) {
            System.out.println("\n\"" + str1 + "\" is equal to \"" + str2 + "\"");
        } else if (result < 0) {
            System.out.println("\n\"" + str1 + "\" is lexicographically less than \"" + str2 + "\"");
        } else {
            System.out.println("\n\"" + str1 + "\" is lexicographically greater than \"" + str2 + "\"");
        }
        
        scanner.close();
    }
}