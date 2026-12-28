// Q17. Q17ShortCircuit
// Prove that && and || short-circuit. Use a != 0 && 10 / a > 1 with a = 0 and explain why there is
// no crash. Then swap the order and see what happens.

public class Q17ShortCircuit {
    public static void main(String[] args) {
        int a = 0;

        // a != 0 is false, so && skips 10 / a. No crash.
        if (a != 0 && 10 / a > 1) {
            System.out.println("&&: condition is true");
        } else {
            System.out.println("&&: condition is false, no crash");
        }

        // a == 0 is true, so || skips 10 / a. No crash.
        if (a == 0 || 10 / a > 1) {
            System.out.println("||: condition is true, no crash");
        }

        // Swapped order: 10 / a runs first and divides by zero.
        if (10 / a > 1 && a != 0) {
            System.out.println("This line never prints");
        }
    }
}

// Output
// &&: condition is false, no crash
// ||: condition is true, no crash
// Exception in thread "main" java.lang.ArithmeticException: / by zero
// at Q17ShortCircuit.main(Q17ShortCircuit.java:22)