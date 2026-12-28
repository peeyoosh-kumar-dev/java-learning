// Q8. Q08VotingEligibility
// Take age and citizenship (true or false) as input. Print "Eligible" only if
// the person is 18 or more and a citizen (&&).

import java.util.Scanner;

public class Q08VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Enter a whole number.");
            scanner.close();
            return;
        }
        int age = scanner.nextInt();

        System.out.print("Are you a citizen (true/false)? ");
        if (!scanner.hasNextBoolean()) {
            System.out.println("Invalid input! Enter true or false.");
            scanner.close();
            return;
        }
        boolean isCitizen = scanner.nextBoolean(); // reads the real value

        if (age < 0) {
            System.out.println("Invalid input! Age cannot be negative.");
        } else if (age >= 18 && isCitizen) { // >= includes 18
            System.out.println("Eligible!");
        } else {
            System.out.println("Not eligible!");
        }

        scanner.close();
    }
}
// Output 1
// Enter age: 11
// Are you a citizen (true/false)? true
// Not eligible!

// Output 2
// Enter age: 20
// Are you a citizen (true/false)? false
// Not eligible!

// Output 3
// Enter age: 18
// Are you a citizen (true/false)? true
// Eligible!

// Output 4
// Enter age: -21
// Are you a citizen (true/false)? true
// Invalid input! Age cannot be negative.

// Output 5
// Enter age: 34
// Are you a citizen (true/false)? 11
// Invalid input! Enter true or false.

// Output 6
// Enter age: ee
// Invalid input! Enter a whole number.