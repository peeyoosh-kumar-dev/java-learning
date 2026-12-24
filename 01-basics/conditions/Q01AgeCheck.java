// Q1. Q01AgeCheck
// Take a user's age as input. Print "Adult" if it is 18 or more, otherwise print "Minor" (if and else).

import java.util.Scanner;

public class Q01AgeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Age = ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a whole number.");
        } else {
            int age = scanner.nextInt();

            if (age < 0 || age > 120) {
                System.out.println("Invalid input! Enter 0 to 120.");
            } else if (age >= 18) {
                System.out.println("Adult");
            } else {
                System.out.println("Minor");
            }
        }

        scanner.close();
    }
}
// Output 1
// Enter Age = 18
// Adult

// Output 2
// Enter Age = 15
// Minor

// Output 3
// Enter Age = -1
// Invalid input! Enter 0 to 120.

// Output 4
// Enter Age = abv
// Invalid input! Enter a whole number.