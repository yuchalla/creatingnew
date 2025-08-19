public class Pentagonalnumbers {
    public static long getPentagonalNumber(int n) {
        return (long) n * (3 * n - 1) / 2;
    }
    
    public static void displayPentagonalNumbers(int count) {
        System.out.println("The first " + count + " pentagonal numbers are:");
        
        for (int i = 1; i <= count; i++) {
            System.out.print(getPentagonalNumber(i) + " ");
            
            // Add a new line after every 10 numbers for better readability
            if (i % 10 == 0) {
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        // displayPentagonalNumbers(50);
        java.util.Scanner number=new java.util.Scanner(System.in);
        System.out.println("Give Number of Pentagonal Numbers to be Returned");
        int num= number.nextInt();
        displayPentagonalNumbers(num);
        number.close();


    }
}