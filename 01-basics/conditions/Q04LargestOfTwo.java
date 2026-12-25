// Q4. Q04LargestOfTwo
// Take two numbers as input and print the larger one. Handle the case when they are equal.

import java.util.Scanner;

public class Q04LargestOfTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Enter a number.");
            return;
        }
        double number1 = scanner.nextDouble();

        System.out.print("Enter 2nd number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid input! Enter a number.");
            return;
        }
        double number2 = scanner.nextDouble();

        if (number1 > number2) {
            System.out.println(number1 + " is larger.");
        } else if (number2 > number1) {
            System.out.println(number2 + " is larger.");
        } else {
            System.out.println("Both numbers are equal.");
        }

        scanner.close();
    }
}

// Output 1
// Enter 1st number = 23
// Enter 2nd number = 12
// 23.0 is larger.

// Output 2
// Enter 1st number = 11
// Enter 2nd number = 11
// Both numbers are equal.

// Output 3
// Enter 1st number = 22
// Enter 2nd number = 54
// 54.0 is larger.