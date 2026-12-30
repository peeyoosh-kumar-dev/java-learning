// Q23. Q23SimpleCalculator
// Take two numbers and an operator (+, -, *, /) as input and
// print the result using switch on a char. Handle division by zero.

import java.util.Scanner;

public class Q23SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter a number.");
            scanner.close();
            return;
        }
        double firstNumber = scanner.nextDouble();

        System.out.print("Enter 2nd number = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter a number.");
            scanner.close();
            return;
        }
        double secondNumber = scanner.nextDouble();

        System.out.print("Choose an operator (+, -, *, /): ");
        String operatorText = scanner.next();
        // reject input like "+-" or "++"
        char operator = operatorText.length() == 1 ? operatorText.charAt(0) : '?';

        switch (operator) {
            case '+':
                System.out.println(firstNumber + " + " + secondNumber + " = " + (firstNumber + secondNumber));
                break;
            case '-':
                System.out.println(firstNumber + " - " + secondNumber + " = " + (firstNumber - secondNumber));
                break;
            case '*':
                System.out.println(firstNumber + " * " + secondNumber + " = " + (firstNumber * secondNumber));
                break;
            case '/':
                if (secondNumber == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println(firstNumber + " / " + secondNumber + " = " + (firstNumber / secondNumber));
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }

        scanner.close();
    }
}

// Output 1
// Enter 1st number = 2.5
// Enter 2nd number = 1.5
// Choose an operator (+, -, *, /): +
// 2.5 + 1.5 = 4.0

// Output 2
// Enter 1st number = 43
// Enter 2nd number = 12
// Choose an operator (+, -, *, /): -
// 43.0 - 12.0 = 31.0

// Output 3
// Enter 1st number = 10
// Enter 2nd number = 45
// Choose an operator (+, -, *, /): *
// 10.0 * 45.0 = 450.0

// Output 4
// Enter 1st number = 23
// Enter 2nd number = 4
// Choose an operator (+, -, *, /): /
// 23.0 / 4.0 = 5.75

// Output 5
// Enter 1st number = 5
// Enter 2nd number = 0
// Choose an operator (+, -, *, /): /
// Cannot divide by zero.

// Output 6
// Enter 1st number = 8
// Enter 2nd number = 2
// Choose an operator (+, -, *, /): %
// Invalid operator!

// Output 7
// Enter 1st number = sd
// Invalid Input! Enter a number.