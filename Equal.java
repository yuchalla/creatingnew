import java.util.Scanner;

public class Equal {
    public static void main(String[] args){
                Scanner scanner = new Scanner(System.in);
        
        // Get main string
        System.out.print("Enter the string1: ");
        String str1 = scanner.nextLine();
        
        // Get ending to check
        System.out.print("Enter the string2: ");
        String str2 = scanner.nextLine();

        System.out.println(str1.equals(str2));
        scanner.close();

    }
}
