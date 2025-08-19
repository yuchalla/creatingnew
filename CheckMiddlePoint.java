import java.util.Scanner;

public class CheckMiddlePoint {

    public static boolean Check(int one,int two,int three){
        return one == (two+three)/2.0 || two== (one+three)/2.0 || three== (one+three)/2.0;
    }

        public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a first number:");
        int first=scanner.nextInt();
        System.out.println("Input a Second number:");
        int second=scanner.nextInt();
        System.out.println("Input a Third number:");
        int three=scanner.nextInt();

        boolean va= Check(first,second,three);
        System.out.println("Check whether the three said numbers has a midpoint! ");
        System.out.println(va);

        scanner.close();

    }
}
