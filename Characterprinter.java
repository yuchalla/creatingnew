import java.util.Scanner;

public class Characterprinter {
    public static void printcharange(char start,char end){
        int count=0;
        for (char c=start;c<=end;c++)
        {
            System.out.print(c + " ");
            count++;

            if(count==20){
                System.out.println();
                count=0;
            }

        }

        if(count!=0){
            System.out.println();
        }
    }

    public static void main(String[] args){
        java.util.Scanner scanner=new Scanner(System.in);
        System.out.println("Enter Starting Character");
        char s=scanner.next().charAt(0);
        System.out.println("Enter Ending Character");
        char e=scanner.next().charAt(0);
        printcharange(s,e);
    
    scanner.close();}
    
}
