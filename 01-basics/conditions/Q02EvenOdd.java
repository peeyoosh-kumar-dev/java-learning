// Q2. Q02EvenOdd
// Take an integer as input and print whether it is even or odd.

import java.util.Scanner;

public class Q02EvenOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the integer = ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter a whole number.");
        } else {
            int number = scanner.nextInt();

            if (number % 2 == 0) {
                System.out.println(number + " is Even.");
            } else {
                System.out.println(number + " is Odd.");
            }
        }
        scanner.close();
    }
}
// Output 1
// Enter the integer = 35
// 35 is Odd.

// Output 2
// Enter the integer = -56
// -56 is Even.

// Output 3
// Enter the integer = as
// Invalid Input! Enter a whole number.