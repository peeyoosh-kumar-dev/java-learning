// Q3. Q03Arithmetic
// Store two numbers and print their sum, difference, product, quotient and remainder.

public class Q03Arithmetic {
    public static void main(String[] args) {
        int firstNumber = 17;
        int secondNumber = 5;

        int sum = firstNumber + secondNumber;
        int difference = firstNumber - secondNumber;
        int product = firstNumber * secondNumber;
        int quotient = firstNumber / secondNumber;
        int remainder = firstNumber % secondNumber;
        double exactQuotient = (double) firstNumber / secondNumber;

        System.out.println("Sum of " + firstNumber + " and " + secondNumber + " = " + sum);
        System.out.println("Difference between " + firstNumber + " and " + secondNumber + " = " + difference);
        System.out.println("Product of " + firstNumber + " and " + secondNumber + " = " + product);
        System.out.println("Quotient of " + firstNumber + " and " + secondNumber + " = " + quotient);
        System.out.println("Remainder of " + firstNumber + " and " + secondNumber + " = " + remainder);
        System.out.println("Exact quotient of " + firstNumber + " and " + secondNumber + " = " + exactQuotient);
    }
}
// Output
// Sum of 17 and 5 = 22
// Difference between 17 and 5 = 12
// Product of 17 and 5 = 85
// Quotient of 17 and 5 = 3
// Remainder of 17 and 5 = 2
// Exact quotient of 17 and 5 = 3.4