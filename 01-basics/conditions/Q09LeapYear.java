// Q9. Q09LeapYear
// Take a year as input and check if it is a leap year. Use %, && and || together.

import java.util.Scanner;

public class Q09LeapYear {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Year: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers only.");
            scanner.close();
            return;
        }

        int year = scanner.nextInt();

        if (year < 0) {
            System.out.println("Invalid Input! Year can't be negative.");
        } else if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println("Leap Year.");
        } else {
            System.out.println("Not a Leap Year!");
        }

        scanner.close();
    }
}

// Output 1
// Enter Year: 2024
// Leap Year.

// Output 2
// Enter Year: 2400
// Leap Year.

// Output 3
// Enter Year: 1900
// Not a Leap Year!

// Output 4
// Enter Year: -1200
// Invalid Input! Year can't be negative.

// Output 5
// Enter Year: tg
// Invalid Input! Enter whole numbers only.