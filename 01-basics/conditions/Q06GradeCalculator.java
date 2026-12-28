// Q6. Q06GradeCalculator
// Take marks (0 to 100) as input and print the grade: 90+ is A, 80+ is B, 70+ is C, 60+ is D,
// below 60 is F. Think about the order of conditions.

import java.util.Scanner;

public class Q06GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Marks = ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal number.");
            scanner.close();
            return;
        }
        double marks = scanner.nextDouble();

        if (marks >= 0 && marks <= 100) {
            if (marks >= 90) {
                System.out.println("Grade: A");
            } else if (marks >= 80) {
                System.out.println("Grade: B");
            } else if (marks >= 70) {
                System.out.println("Grade: C");
            } else if (marks >= 60) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: F");
            }
        } else {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }
        scanner.close();
    }
}
// Output 1
// Enter Marks = 98.3
// Grade: A

// Output 2
// Enter Marks = 80
// Grade: B

// Output 3
// Enter Marks = 32.4
// Grade: F

// Output 4
// Enter Marks = a537
// Invalid Input! Enter whole or decimal number.

// Output 5
// Enter Marks = -8
// Marks must be between 0 and 100.