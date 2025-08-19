import java.util.Scanner;

public class ConcatString {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("String 1:");
        String str1 = scanner.nextLine();
        System.out.println("String 2:");
        String str2 = scanner.nextLine();

        System.out.println("The Concatenated String:" + str1 + " " + str2);

        scanner.close();
                

    }
}
