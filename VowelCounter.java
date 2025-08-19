public class VowelCounter {
    public static int countVowels(String str) {
        int count = 0;
        
        // Convert string to lowercase to check for both upper and lower case vowels
        str = str.toLowerCase();
        
        // Check each character in the string
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // Check if character is a vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        
        return count;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        // Get input string
        System.out.print("Input the string: ");
        String input = scanner.nextLine();
        
        // Count vowels
        int vowelCount = countVowels(input);
        
        // Display result
        System.out.println("Number of vowels in the string: " + vowelCount);
        
        scanner.close();
    }
}