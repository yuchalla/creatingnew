public class FindSmallestNumber {
    
    public static int findSmallestWithIf(int num1, int num2, int num3) {  // removed []
        if (num1 <= num2 && num1 <= num3) {
            return num1;
        } else if (num2 <= num1 && num2 <= num3) {
            return num2;
        } else {
            return num3;
        }
    }

    public static void main(String[] args) {
        // Test data
        int first = 25;
        int second = 37;
        int third = 29;
        
        // Find smallest number
        int smallest = findSmallestWithIf(first, second, third);
        
        // Print result
        System.out.println("The smallest number among " + first + ", " + 
                          second + ", and " + third + " is: " + smallest);
    }
}