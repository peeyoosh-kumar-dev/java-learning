// Store two numbers and print their sum, difference, product, quotient and remainder.

public class Q03Arithmetic {
    public static void main(String[] args) {
        double num1 = 24;
        double num2 = 4;
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;
        double remainder = num1 % num2;
        System.out.println("Sum of " + num1 + " and " + num2 + " = " + sum);
        System.out.println("Difference between " + num1 + " and " + num2 + " = " + difference);
        System.out.println("Product of " + num1 + " and " + num2 + " = " + product);
        System.out.println("Quotient of " + num1 + " and " + num2 + " = " + quotient);
        System.out.println("Remainder of " + num1 + " and " + num2 + " = " + remainder);

        int a = 17;
        int b = 5;
        System.out.println("int Quotient = " + (a / b));
        System.out.println("int Remainder = " + (a % b));

        double c = 17;
        double d = 5;
        System.out.println("double Quotient = " + (c / d));
        System.out.println("double Remainder = " + (c % d));
    }
}
// Output
// Sum of 24.0 and 4.0 = 28.0
// Difference between 24.0 and 4.0 = 20.0
// Product of 24.0 and 4.0 = 96.0
// Quotient of 24.0 and 4.0 = 6.0
// Remainder of 24.0 and 4.0 = 0.0
// int Quotient = 3
// int Remainder = 2
// double Quotient = 3.4
// double Remainder = 2.0