// Q7. Q07InvalidMarks
// Extend Q06: if marks are below 0 or above 100, print "Invalid marks" using ||.

import java.util.Scanner;

public class Q07InvalidMarks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Marks = ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid Input! Enter whole or decimal number.");
            scanner.close();
            return;
        }
        double marks = scanner.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks! Enter marks between 0 and 100.");
        } else {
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
        }
        scanner.close();
    }
}
// Output 1
// Enter Marks = 101
// Invalid Marks! Enter marks between 0 and 100.

// Output 2
// Enter Marks = -1
// Invalid Marks! Enter marks between 0 and 100.

// Output 3
// Enter Marks = 100
// Grade: A