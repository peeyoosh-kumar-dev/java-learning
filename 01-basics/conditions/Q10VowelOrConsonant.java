// Q10. Q10VowelOrConsonant
// Take a letter as input and print whether it is a vowel or a consonant. Handle both upper and lower case.

import java.util.Scanner;

public class Q10VowelOrConsonant {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a letter: ");
        String input = scanner.nextLine().trim();

        if (input.length() != 1) {
            System.out.println("Invalid input! Enter a single letter.");
        } else {
            char letter = Character.toLowerCase(input.charAt(0));

            if (!Character.isLetter(letter)) {
                System.out.println("Invalid input! Enter a letter.");
            } else if (letter == 'a' || letter == 'e' || letter == 'i'
                    || letter == 'o' || letter == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        }

        scanner.close();
    }
}
// Output 1
// Enter a letter: e
// Vowel

// Output 2
// Enter a letter: 11
// Invalid input! Enter a single letter.

// Output 3
// Enter a letter: I
// Vowel

// Output 4
// Enter a letter: B
// Consonant

// Output 5
// Enter a letter: apple
// Invalid input! Enter a single letter.

// Output 6
// Enter a letter: @
// Invalid input! Enter a letter.