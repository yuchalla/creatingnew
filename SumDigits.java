public class SumDigits {

    public static int Digit(int number) {
        number = Math.abs(number);
        int sum=0;
        while (number>0){
            sum+=number%10;
            number=number/10;
        }
        return sum;

    }
    public static void main(String[] args){
        java.util.Scanner scn=new java.util.Scanner(System.in);
        System.out.println("Give the Number");
        int value=scn.nextInt();
        int sum_value=Digit(value);
        System.out.println(sum_value);
        scn.close();


    }
}