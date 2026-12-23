// Q18. Q18Overflow
// Add 1 to Integer.MAX_VALUE and explain the result.

public class Q18Overflow {
    public static void main(String[] args) {
        int maxInt = Integer.MAX_VALUE;
        System.out.println("Maximum Integer Value = " + maxInt);

        // Integer Overflow:
        // An int uses 32 bits to store signed integer values.
        // Adding 1 to Integer.MAX_VALUE causes the value to wrap around.
        // The result becomes Integer.MIN_VALUE (-2147483648).
        int overflowedValue = maxInt + 1;
        System.out.println("Maximum Integer Value after adding 1 = " + overflowedValue);
    }
}

// Output
// Maximum Integer Value = 2147483647
// Maximum Integer Value after adding 1 = -2147483648