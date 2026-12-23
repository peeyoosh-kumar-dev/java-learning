// Q16. Q16TypeRanges
// Declare byte, short, long and float variables
// and print their minimum and maximum values.

public class Q16TypeRanges {
    public static void main(String[] args) {

        byte byteValue = 100;
        short shortValue = 30000;
        long longValue = 8_000_000_000L;
        float floatValue = 9.5f;

        // Byte range
        System.out.println("byte value = " + byteValue);
        System.out.println("byte minimum = " + Byte.MIN_VALUE);
        System.out.println("byte maximum = " + Byte.MAX_VALUE);

        // Short range
        System.out.println("\nshort value = " + shortValue);
        System.out.println("short minimum = " + Short.MIN_VALUE);
        System.out.println("short maximum = " + Short.MAX_VALUE);

        // Long range
        System.out.println("\nlong value = " + longValue);
        System.out.println("long minimum = " + Long.MIN_VALUE);
        System.out.println("long maximum = " + Long.MAX_VALUE);

        // Float range
        System.out.println("\nfloat value = " + floatValue);
        System.out.println("float minimum = " + -Float.MAX_VALUE);
        System.out.println("float maximum = " + Float.MAX_VALUE);

        // Smallest positive nonzero float
        System.out.println("float smallest positive value = "
                + Float.MIN_VALUE);
    }
}

// Output
// byte value = 100
// byte minimum = -128
// byte maximum = 127
//
// short value = 30000
// short minimum = -32768
// short maximum = 32767
//
// long value = 8000000000
// long minimum = -9223372036854775808
// long maximum = 9223372036854775807
//
// float value = 9.5
// float minimum = -3.4028235E38
// float maximum = 3.4028235E38
// float smallest positive value = 1.4E-45