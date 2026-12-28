// Q12. Q12NestedIf
// Take a number as input. If it is positive, check inside if it is even or odd (nested if).
// If not positive, print "Not positive".

import java.util.Scanner;

public class Q12NestedIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number = ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }
        int number = scanner.nextInt();

        if (number > 0) {
            System.out.println(number + " is Positive.");
            if (number % 2 == 0) {
                System.out.println(number + " is Even.");
            } else {
                System.out.println(number + " is Odd.");
            }
        } else {
            System.out.println("Not Positive!");
        }
        scanner.close();
    }
}
// Output 1
// Enter the number = 23
// 23 is Positive.
// 23 is Odd.

// Output 2
// Enter the number = -12
// Not Positive!

// Output 3
// Enter the number = 10
// 10 is Positive.
// 10 is Even.

// Output 4
// Enter the number = abc
// Invalid Input! Enter whole numbers.

// Output 5
// Enter the number = 0
// Not Positive!