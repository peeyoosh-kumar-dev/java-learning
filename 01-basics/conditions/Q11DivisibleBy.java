// Q11. Q11DivisibleBy
// Take a number as input and check if it is divisible by both 3 and 5, only 3, only 5, or neither.

import java.util.Scanner;

public class Q11DivisibleBy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number = ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }

        int number = scanner.nextInt();

        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println(number + " is divisible by both 3 and 5.");
        } else if (number % 3 == 0) {
            System.out.println(number + " is divisible by 3 only.");
        } else if (number % 5 == 0) {
            System.out.println(number + " is divisible by 5 only.");
        } else {
            System.out.println(number + " is divisible by neither 3 nor 5.");
        }

        scanner.close();
    }
}
// Output 1
// Enter the number = 55
// 55 is divisible by 5 only.

// Output 2
// Enter the number = 12
// 12 is divisible by 3 only.

// Output 3
// Enter the number = 30
// 30 is divisible by both 3 and 5.

// Output 4
// Enter the number = 11/23
// Invalid Input! Enter whole numbers.

// Output 5
// Enter the number = 52
// 52 is divisible by neither 3 nor 5.

// Output 6
// Enter the number = 0
// 0 is divisible by both 3 and 5.

// Output 7
// Enter the number = -15
// -15 is divisible by both 3 and 5.