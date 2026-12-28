// Q18. Q18NotOperator
// Use ! to check that a number is not in the range 1 to 10.

import java.util.Scanner;

public class Q18NotOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number = ");
        if(!scanner.hasNextDouble()){
            System.out.println("Invalid Input! Enter whole or decimal numbers.");
            scanner.close();
            return;
        }
        double number = scanner.nextDouble();

        if (!(number >= 1 && number <= 10)) {
            System.out.println(number + " is not in the range 1 to 10.");
        } else {
            System.out.println(number + " is in the range 1 to 10.");
        }

        scanner.close();
    }
}
// Output 1
// Enter the number = 0
// 0.0 is not in the range 1 to 10.

// Output 2
// Enter the number = 1
// 1.0 is in the range 1 to 10.

// Output 3
// Enter the number = 4/2
// Invalid Input! Enter whole or decimal numbers.

// Output 4
// Enter the number = 11
// 11.0 is not in the range 1 to 10.