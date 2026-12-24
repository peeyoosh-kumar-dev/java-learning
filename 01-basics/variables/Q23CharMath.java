// Q23. Q23CharMath
// Add 1 to the char 'A', then print it as a number and as a letter.

public class Q23CharMath {
    public static void main(String[] args) {

        char letter = 'A';

        // 'A' is 65 in Unicode. letter + 1 is an int (66),
        // so (char) is needed to store it as a letter again.

        letter = (char) (letter + 1);

        System.out.println("As a number = " + (int) letter);
        System.out.println("As a letter = " + letter);

    }
}

// Output:
// As a number = 66
// As a letter = B
