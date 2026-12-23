// Q20. Q20CompoundAssignment
// Use +=, -=, *=, /= and %= on a number.

public class Q20CompoundAssignment {
    public static void main(String[] args) {

        int num = 20;

        // Add 5 and assign the result
        num += 5;
        System.out.println("After += 5: " + num);

        // Subtract 5 and assign the result
        num -= 5;
        System.out.println("After -= 5: " + num);

        // Multiply by 2 and assign the result
        num *= 2;
        System.out.println("After *= 2: " + num);

        // Divide by 4 and assign the result
        num /= 4;
        System.out.println("After /= 4: " + num);

        // Find the remainder after division by 3
        num %= 3;
        System.out.println("After %= 3: " + num);
    }
}
// Output
// After += 5: 25
// After -= 5: 20
// After *= 2: 40
// After /= 4: 10
// After %= 3: 1