// Q19. Q19TriangleType
// Take three sides as input. Print equilateral, isosceles or scalene. Check first whether
// they can form a triangle (sum of any two sides is greater than the third).

import java.util.Scanner;

public class Q19TriangleType {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 1st side of triangle = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal numbers.");
            scanner.close();
            return;
        }
        double firstSide = scanner.nextDouble();

        System.out.print("Enter 2nd side of triangle = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal numbers.");
            scanner.close();
            return;
        }
        double secondSide = scanner.nextDouble();

        System.out.print("Enter 3rd side of triangle = ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal numbers.");
            scanner.close();
            return;
        }
        double thirdSide = scanner.nextDouble();

        if (firstSide <= 0 || secondSide <= 0 || thirdSide <= 0) {
            System.out.println("Invalid Input! Sides must be greater than 0.");
        } else if (!(firstSide + secondSide > thirdSide
                && firstSide + thirdSide > secondSide
                && secondSide + thirdSide > firstSide)) {
            System.out.println("Invalid Input! Sum of any two sides must be greater than the third side.");
        } else if (firstSide == secondSide && secondSide == thirdSide) {
            System.out.println("Equilateral Triangle");
        } else if (firstSide == secondSide || secondSide == thirdSide || firstSide == thirdSide) {
            System.out.println("Isosceles Triangle");
        } else {
            System.out.println("Scalene Triangle");
        }

        scanner.close();
    }
}
// Output 1
// Enter 1st side of triangle = 1
// Enter 2nd side of triangle = 2
// Enter 3rd side of triangle = 3
// Invalid Input! Sum of any two sides must be greater than the third side.

// Output 2
// Enter 1st side of triangle = 34
// Enter 2nd side of triangle = -12
// Enter 3rd side of triangle = 33
// Invalid Input! Sides must be greater than 0.

// Output 3
// Enter 1st side of triangle = 12
// Enter 2nd side of triangle = 12
// Enter 3rd side of triangle = 12
// Equilateral Triangle

// Output 4
// Enter 1st side of triangle = 7.5
// Enter 2nd side of triangle = 5.7
// Enter 3rd side of triangle = 7.5
// Isosceles Triangle

// Output 5
// Enter 1st side of triangle = 3
// Enter 2nd side of triangle = 4
// Enter 3rd side of triangle = 5
// Scalene Triangle