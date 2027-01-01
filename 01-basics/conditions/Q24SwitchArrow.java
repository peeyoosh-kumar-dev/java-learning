// Q24. Q24SwitchArrow
// Rewrite Q20 using the new arrow syntax (case 1 -> ...). What is different from the old style?

import java.util.Scanner;

public class Q24SwitchArrow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }
        int day = scanner.nextInt();

        // Difference from the old switch:
        // 1. No break is needed with ->.
        // 2. There is no fall-through, only the matching case runs.
        // 3. One case can have many values: case 6, 7 -> ...
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid Day Number!");
        }

        scanner.close();
    }
}

// Output 1
// Enter day number (1-7): 2
// Tuesday

// Output 2
// Enter day number (1-7): 4
// Thursday

// Output 3
// Enter day number (1-7): 8
// Invalid Day Number!

// Output 4
// Enter day number (1-7): ans
// Invalid Input! Enter whole numbers.