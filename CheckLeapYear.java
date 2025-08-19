public class CheckLeapYear {

    public static void leapyear(int n){

        if(n!=0){
            if((n%4==0 && n%100!=0 )||( n%400==0)){
                System.out.println("True");
            }
        else System.out.println("False");
            }


    }
    public static void main(String[] args){
        java.util.Scanner scanner=new java.util.Scanner(System.in);
        System.out.println("Enter the Year to Check");
        int number=scanner.nextInt();
        leapyear(number);
        scanner.close(); 
    }
}
