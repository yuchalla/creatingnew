public class Extract {

    public static int FirstChar(int number){
        int sign = (number < 0) ? -1 : 1;
    
        // Get absolute value
        number = Math.abs(number);
        
        // If number is single digit, return it with sign
        if (number < 10) {
            return number * sign;
        }
        
        // Keep dividing by 10 until we get to the first digit
        while (number >= 10) {
            number = number / 10;
        }
        
        // Return with original sign
        return number * sign;
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        // Get input string
        System.out.print("Input an integer (positive/negative):");
        int input = scanner.nextInt();
        
        // Find and display middle character(s)
        int FirstChar = FirstChar(input);
        System.out.println("Extract the first digit from the said integer: " );
        System.out.println(FirstChar);
        
        scanner.close();
    }
}
