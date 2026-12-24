// Q21. Q21Scope
// Declare a variable inside { } and try to use it outside. Why does it fail?

public class Q21Scope {
    public static void main(String[] args) {

        {
            int blockNumber = 4523;
            System.out.println("Inside block = " + blockNumber);
        }

        // blockNumber is declared inside { }, so its scope ends at the closing }.
        // Outside the block, the compiler does not know this name.
        // System.out.println(blockNumber); // Compilation error: cannot find symbol
    }
}

// Output
// Inside block = 4523