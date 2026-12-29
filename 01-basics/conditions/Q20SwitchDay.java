// Q20. Q20SwitchDay
// Take a number from 1 to 7 as input and print the day name using an old-style switch with break.
// Use default for invalid numbers.

import java.util.Scanner;

public class Q20SwitchDay {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }
        int day = scanner.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid day number");
        }

        scanner.close();
    }
}
// Output 1
// Enter day number (1-7): 7
// Sunday

// Output 2
// Enter day number (1-7): 3
// Wednesday

// Output 3
// Enter day number (1-7): -1
// Invalid day number

// Output 4
// Enter day number (1-7): ads
// Invalid Input! Enter whole numbers.