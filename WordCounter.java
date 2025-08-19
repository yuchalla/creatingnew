public class WordCounter {
    public static int countWords(String str) {
        // Handle empty or null strings
        if (str == null || str.isEmpty()) {
            return 0;
        }
        
        // Split the string using whitespace as delimiter and count words
        String[] words = str.trim().split("\\s+");
        return words.length;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        // Get input string
        System.out.print("Input the string: ");
        String input = scanner.nextLine();
        
        // Count words
        int wordCount = countWords(input);
        
        // Display result
        System.out.println("Number of words in the string: " + wordCount);
        
        scanner.close();
    }
}