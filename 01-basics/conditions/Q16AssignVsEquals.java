// Q16. Q16AssignVsEquals
// Write if (x = 5) by mistake and read the compiler error. Then fix it with ==. Why does Java
// reject this, but some other languages allow it?

public class Q16AssignVsEquals {
    public static void main(String[] args) {
        int x = 10;

        // Wrong: = assigns 5 to x, and the result is an int
        // if (x = 5) { }
        // error: incompatible types: int cannot be converted to boolean

        // Correct: == compares, and the result is a boolean
        if (x == 5) {
            System.out.println("x is 5");
        } else {
            System.out.println("x is not 5");
        }

        // Java needs a boolean inside if ( ).
        // C, C++ and JavaScript also accept numbers (non-zero means true),
        // so this mistake can stay hidden there.
    }
}

// Output
// x is not 5