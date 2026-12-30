// Q21. Q21SwitchFallthrough
// Remove one break from your switch in Q20 and see what happens. Explain fall-through.
// Then use it on purpose to print "Weekday" for 1 to 5 and "Weekend" for 6 and 7.

import java.util.Scanner;

public class Q21SwitchFallthrough {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid Input! Enter whole numbers.");
            scanner.close();
            return;
        }
        int day = scanner.nextInt();

        // Fall-through: without break, Java also runs the code of the next case.
        // Example: if case 6 in Q20 has no break, input 6 prints Saturday and Sunday.
        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day number");
        }

        scanner.close();
    }
}
// Output 1
// Enter day number (1-7): 1
// Weekday

// Output 2
// Enter day number (1-7): 5
// Weekday

// Output 3
// Enter day number (1-7): 7
// Weekend

// Output 4
// Enter day number (1-7): 8
// Invalid day number

// Output 5
// Enter day number (1-7): 6
// Weekend