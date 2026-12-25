// Q5. Q05LargestOfThree
// Take three numbers as input and print the largest using if and else if.

import java.util.Scanner;

public class Q05LargestOfThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal number.");
            return;
        }
        double number1 = scanner.nextDouble();

        System.out.print("Enter 2nd number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal number.");
            return;
        }
        double number2 = scanner.nextDouble();

        System.out.print("Enter 3rd number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal number.");
            return;
        }
        double number3 = scanner.nextDouble();

        double largest = number1;
        if (number2 > largest) {
            largest = number2;
        }
        if (number3 > largest) {
            largest = number3;
        }
        System.out.println(largest + " is largest.");

        scanner.close();
    }
}
// Output 1
// Enter 1st number = 10
// Enter 2nd number = 20
// Enter 3rd number = 30
// 30.0 is largest.

// Output 2
// Enter 1st number = 22
// Enter 2nd number = 13
// Enter 3rd number = 63
// 63.0 is largest.

// Output 3
// Enter 1st number = 12.64
// Enter 2nd number = 85.23
// Enter 3rd number = 4.13
// 85.23 is largest.

// Output 4
// Enter 1st number = -334
// Enter 2nd number = -112
// Enter 3rd number = -431
// -112.0 is largest.