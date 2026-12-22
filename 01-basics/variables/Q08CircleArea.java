// Q8. Q08CircleArea
// Calculate the area of a circle using a final variable for PI.

public class Q08CircleArea {
    public static void main(String[] args) {
        final double PI = 3.14159;
        double radius = 10;
        double area = PI * radius * radius;
        System.out.printf("Area of the circle = %.2f%n", area);
    }
}
// Output
// Area of the circle = 314.16