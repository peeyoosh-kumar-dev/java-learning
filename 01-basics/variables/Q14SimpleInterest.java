// Q14. Q14SimpleInterest
// Calculate simple interest from principal, rate and time.

import java.util.Scanner;

public class Q14SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the principal amount = ");
        double principal = sc.nextDouble();

        System.out.print("Enter the annual rate of interest = ");
        double rate = sc.nextDouble();

        System.out.print("Enter the time in years = ");
        double time = sc.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;
        double totalAmount = principal + simpleInterest;

        System.out.println("Simple Interest: " + simpleInterest);
        System.out.println("Total Amount: " + totalAmount);

        sc.close();
    }
}
// Output
// Enter the principal amount = 4500
// Enter the annual rate of interest = 5
// Enter the time in years = 3
// Simple Interest: 675.0
// Total Amount: 5175.0