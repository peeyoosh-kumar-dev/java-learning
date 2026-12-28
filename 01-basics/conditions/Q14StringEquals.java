// Q14. Q14StringEquals
// Compare two String values using == and using equals(). Create them with new String("hi")
// to see the difference, and explain why == can be wrong.

public class Q14StringEquals {
    public static void main(String[] args) {
        String first = new String("hi");
        String second = new String("hi");

        System.out.println("Using == : " + (first == second));
        System.out.println("Using equals(): " + first.equals(second));

        // == checks if both variables point to the same object.
        // new String() creates two different objects, even with the same text.
        // equals() compares the text, so use it to compare Strings.
    }
}
// Output
// Using == : false
// Using equals(): true