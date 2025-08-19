public class Rev {
    public static void main(String[] args) {
        String original = "yugandhar";
        
        // Method 1: Using a for loop
        String reversedFor = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversedFor = reversedFor + original.charAt(i);
        }
        
        System.out.println("Original: " + original);
        System.out.println("Reversed (for loop): " + reversedFor);
        
        // Method 2: Using a while loop
        String reversedWhile = "";
        int i = original.length() - 1;
        while (i >= 0) {
            reversedWhile = reversedWhile + original.charAt(i);
            i--;
        }
        
        System.out.println("Reversed (while loop): " + reversedWhile);
        
    }
}