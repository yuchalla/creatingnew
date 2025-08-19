public class MiddleCharacter {
    public static String findMiddleChar(String str) {
        int length = str.length();
        int middle = length / 2;
        
        // If length is even, return single middle character
        if (length % 2 == 0) {
            return String.valueOf(str.charAt(middle - 1));
        } 
        // If length is odd, return two middle characters
        else {
            return String.valueOf(str.charAt(middle));
        }
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        // Get input string
        System.out.print("Input a string: ");
        String input = scanner.nextLine();
        
        // Find and display middle character(s)
        String middleChar = findMiddleChar(input);
        System.out.println("The middle character in the string: " + middleChar);
        
        scanner.close();
    }
}