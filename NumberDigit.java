import java.util.Scanner;

public class NumberDigit {

    public static int CountDigit(int number){
       
        if (number == 0) {
            return 0;
        }
        
        int count = 0;
        
        // Process each digit
        while (number > 0) {
            // Extract the last digit
            int digit = number % 10;
            
            // Check if digit is 2
            if (digit == 2) {
                count++;
            }
            
            // Remove the last digit
            number = number / 10;
        }
        
        return count;
       
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a number:");
        int numb=scanner.nextInt();
        int value= CountDigit(numb);
        System.out.println(value);
        scanner.close();

    }
}
