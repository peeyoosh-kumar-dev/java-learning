// Q17. Q17TypeCasting
// Convert an int to double, then a double to int. What gets lost?

public class Q17TypeCasting {
    public static void main(String[] args) {

        int number = 345;
        double intAsDouble = number;

        // Widening: No data is lost.
        // 345 is automatically converted to 345.0.

        System.out.println("int value = " + number);
        System.out.println("After conversion to double = " + intAsDouble);

        double price = 25.25;
        int doubleAsInt = (int) price;

        // Narrowing: Decimal part (.25) is lost.
        // Java removes the decimal part without rounding.

        System.out.println("double value = " + price);
        System.out.println("After conversion to int = " + doubleAsInt);

    }
}
// Output
// int value = 345
// After conversion to double = 345.0
// double value = 25.25
// After conversion to int = 25