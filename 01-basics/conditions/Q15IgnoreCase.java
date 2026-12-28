// Q15. Q15IgnoreCase
// Take a word as input and check if it equals "Java", ignoring case (equalsIgnoreCase).

import java.util.Scanner;

public class Q15IgnoreCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the word = ");
        String word = scanner.nextLine();
        if (!word.matches("[a-zA-Z]+")) {
            System.out.println("Invalid Input! Enter English alphabets only.");
            scanner.close();
            return;
        }
        String wordJava = "Java";

        if(word.equalsIgnoreCase(wordJava)){
            System.out.println("Matches!");
        }else{
            System.out.println("Not a match!");
        }

        scanner.close();
    }
}
// Output 1
// Enter the word = java
// Matches!

// Output 2
// Enter the word = hello
// Not a match!