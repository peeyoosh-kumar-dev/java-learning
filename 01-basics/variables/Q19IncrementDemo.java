// Q19. Q19IncrementDemo
// Show the difference between x++ and ++x.

public class Q19IncrementDemo {
    public static void main(String[] args) {
        int x = 24;
        int y = x++; // y gets the old value (24), then x becomes 25
        System.out.println("After y = x++: y = " + y + ", x = " + x);

        int u = 55;
        int v = ++u; // u becomes 56 first, then v gets 56
        System.out.println("After v = ++u: v = " + v + ", u = " + u);
    }
}

// Output
// After y = x++: y = 24, x = 25
// After v = ++u: v = 56, u = 56