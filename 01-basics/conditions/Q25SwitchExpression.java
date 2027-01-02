// Q25. Q25SwitchExpression
// Use a switch expression that returns a value: take a month number and give the number of days in it
// (ignore leap years). Use yield or arrow style, and group cases like case 4, 6, 9, 11 ->.

import java.util.Scanner;

public class Q25SwitchExpression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Month Number = ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }
        int monthNumber = scanner.nextInt();

        // A switch expression returns a value, so we can store it.
        int days = switch (monthNumber) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 28;
            default -> -1; // wrong month
        };

        if (days == -1) {
            System.out.println("Wrong Month Number!");
        } else {
            System.out.println(days + " days");
        }

        scanner.close();
    }
}

// Output 1
// Enter Month Number = 2
// 28 days

// Output 2
// Enter Month Number = 5
// 31 days

// Output 3
// Enter Month Number = 9
// 30 days

// Output 4
// Enter Month Number = 13
// Wrong Month Number!