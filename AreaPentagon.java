import java.util.Scanner;

public class AreaPentagon {

    public static double calculatevalue(int side_value){
        double area= 1.0/4 * Math.pow(side_value,2)*(Math.sqrt(5 * (5 + 2 * Math.sqrt(5))));
        return area;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the Number of Sides:");
        int side_num= scanner.nextInt();
        System.out.println("Input the Sides:");
        int side_value=scanner.nextInt();

        
        double return_value=calculatevalue(side_value);
        System.out.println("The area of the pentagon is " + return_value);

        scanner.close();



    }
}