import java.util.Scanner;

public class Consecutive {

    public static boolean Checkco(int one,int two,int three){

        if(one < 0 || two < 0 || three <0 ){
            return false;
        }

        if(one<two && two<three){
            return true;
        }
        else return false;

    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a first number:");
        int first=scanner.nextInt();
        System.out.println("Input a Second number:");
        int second=scanner.nextInt();
        System.out.println("Input a Third number:");
        int three=scanner.nextInt();

        boolean va= Checkco(first,second,three);
        System.out.println("Check whether the three said numbers are consecutive or not!" + va);

        scanner.close();

    }

    
}
