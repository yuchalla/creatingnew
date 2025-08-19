
public class FutureInvestment {

    public static void calculateinterest(int am,int in, int ra){
        System.out.println("Years" +'\t'+"FutureValue");

        for (int i=1;i<=ra;i++){
        double compounded_value = am * Math.pow((1+ (0.01*in/12)),i*12);
        System.out.println(i+"\t"+compounded_value);
    }
}

    public static void main(String[] args){
        java.util.Scanner scanner= new java.util.Scanner(System.in);


        System.out.println("Enter the Investment Amount");
        int invest_amount=scanner.nextInt();

        System.out.println("Enter the Interest Rate");
        int interest_rate=scanner.nextInt();

        System.out.println("Enter the Number of Years");
        int no_of_years=scanner.nextInt();

        calculateinterest(invest_amount,interest_rate,no_of_years);

        scanner.close();


    }
    
}

// import java.util.Scanner;
// import java.text.DecimalFormat;

// public class FutureInvestment {
//     public static double calculateFutureValue(double investmentAmount, double annualInterestRate, int years) {
//         double monthlyInterestRate = (annualInterestRate / 100) / 12;
//         int months = years * 12;
        
//         // Formula for compound interest with monthly compounding
//         return investmentAmount * Math.pow(1 + monthlyInterestRate, months);
//     }
    
//     public static void displayInvestmentTable(double investmentAmount, double interestRate, int maxYears) {
//         DecimalFormat df = new DecimalFormat("#.##");
        
//         // Print table header
//         System.out.println("\nYears\tFutureValue");
//         System.out.println("-------------------");
        
//         // Calculate and display future value for each year
//         for (int year = 1; year <= maxYears; year++) {
//             double futureValue = calculateFutureValue(investmentAmount, interestRate, year);
//             System.out.println(year + "\t$" + df.format(futureValue));
//         }
//     }

//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);
        
//         // Get input from user
//         System.out.print("Input the investment amount: ");
//         double investmentAmount = scanner.nextDouble();
        
//         System.out.print("Input the rate of interest (%): ");
//         double interestRate = scanner.nextDouble();
        
//         System.out.print("Input number of years: ");
//         int years = scanner.nextInt();
        
//         // Display investment growth table
//         displayInvestmentTable(investmentAmount, interestRate, years);
        
//         scanner.close();
//     }
// }