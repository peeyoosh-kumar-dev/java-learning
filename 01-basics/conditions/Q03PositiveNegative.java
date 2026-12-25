// Q3. Q03PositiveNegative
// Take a number as input and print whether it is positive, negative or zero (if, else if, else).

import java.util.Scanner;

public class Q03PositiveNegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number = ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter a whole or decimal number.");
        } else {
            double number = scanner.nextDouble();

            if (number > 0) {
                System.out.println(number + " is Positive.");
            } else if (number < 0) {
                System.out.println(number + " is Negative.");
            } else {
                System.out.println("Zero");
            }
        }

        scanner.close();
    }
}
// Output 1
// Enter the number = 22.56
// 22.56 is Positive

// Output 2
// Enter the number = -34
// -34.0 is Negative

// Output 3
// Enter the number = 0
// Zero

// Output 4
// Enter the number = dre
// Invalid Input! Enter a whole or decimal number.